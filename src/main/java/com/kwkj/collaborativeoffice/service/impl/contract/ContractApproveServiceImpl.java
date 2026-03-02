package com.kwkj.collaborativeoffice.service.impl.contract;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.dto.contract.ContractApproveDTO;
import com.kwkj.collaborativeoffice.bean.entity.contract.ContractApprovalRecord;
import com.kwkj.collaborativeoffice.bean.entity.contract.ContractCollaborator;
import com.kwkj.collaborativeoffice.bean.entity.contract.ContractMain;
import com.kwkj.collaborativeoffice.bean.vo.contract.ApprovalPageDetailVo;
import com.kwkj.collaborativeoffice.bean.vo.contract.CollaboratorVo;
import com.kwkj.collaborativeoffice.bean.vo.contract.ContractDetailVo;
import com.kwkj.collaborativeoffice.bean.vo.contract.PendingContractVo;
import com.kwkj.collaborativeoffice.enums.contract.ApprovalResultEnum;
import com.kwkj.collaborativeoffice.enums.contract.ContractStatusEnum;
import com.kwkj.collaborativeoffice.exception.GlobalException;
import com.kwkj.collaborativeoffice.mapper.contract.ContractApproveMapper;
import com.kwkj.collaborativeoffice.mapper.contract.ContractMapper;
import com.kwkj.collaborativeoffice.service.contract.ContractApproveService;
import com.kwkj.collaborativeoffice.service.contract.ContractCollaboratorService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.TaskService;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.camunda.bpm.engine.task.Task;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContractApproveServiceImpl extends BaseService<ContractApproveMapper, ContractApprovalRecord> implements ContractApproveService {
    @Resource
    private ContractCollaboratorService collaboratorService;

    // 引入 Camunda 引擎服务
    private final RuntimeService runtimeService;
    private final TaskService taskService;

    private final ContractApproveMapper approveMapper;
    private final ContractMapper contractMapper;

    private static final String PROCESS_DEF_KEY = "contract-approval";

    // 提交合同到审批
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void submitApproval(Long contractId,Long userId){
        ContractMain contract=contractMapper.selectById(contractId);
        if(contract==null || !contract.getStatusCode().equals(ContractStatusEnum.DRAFT.getCode())){
            throw new GlobalException("仅草稿状态的合同可提交审批");
        }

        // 设置流程变量
        Map<String,Object> variables= new HashMap<>();
        variables.put("contractId",contractId);
        // 提交合同的人
        variables.put("initiator",userId);
        // todo:根据业务逻辑获取审批人 ID
        String approver=getApproverByContent(contract);
        variables.put("approver",approver);

        ProcessInstance instance = runtimeService.startProcessInstanceByKey(PROCESS_DEF_KEY,String.valueOf(contractId),variables);

        // 更新业务表状态和绑定 processInstanceId
        contract.setStatusCode(ContractStatusEnum.PENDING.getCode());

        contract.setProcessInstanceId(instance.getId());
        contractMapper.updateById(contract);
    }

    // 获取待审批列表
    @Override
    public List<PendingContractVo> getPendingList(Long userId){
        // 从 Camunda 查询当前用户的待办任务
        List<Task> tasks = taskService.createTaskQuery()
                .taskAssignee(String.valueOf(userId))
                .active()
                .orderByTaskCreateTime().desc().list();

        if(CollectionUtils.isEmpty(tasks)){
            return new ArrayList<>();
        }

        // 提取 processInstanceIds
        Set<String> processInstanceIds = tasks.stream()
                .map(Task::getProcessInstanceId)
                .collect(Collectors.toSet());

        List<ContractMain> contracts = contractMapper.selectList(
                new LambdaQueryWrapper<ContractMain>()
                        .in(ContractMain::getProcessInstanceId,processInstanceIds)
        );

        // List 变Map
        Map<String,ContractMain> contractMap=contracts.stream().collect(Collectors.toMap(ContractMain::getProcessInstanceId,c->c));

        // 组装成 Vo 返回前端
        return tasks.stream().map(task->{
            PendingContractVo vo=new PendingContractVo();
            vo.setTaskId(task.getId());
            vo.setCreateTime(LocalDateTime.ofInstant(task.getCreateTime().toInstant(), ZoneId.systemDefault()));

            ContractMain contract=contractMap.get(task.getProcessInstanceId());
            if(contract!=null){
                vo.setContractId(contract.getId());
                vo.setContractName(contract.getContractName());
                vo.setContractCode(contract.getContractCode());
                // vo.setSubmitterName
                if(userId==123L){
                    vo.setSubmitterName("张三");
                }
            }
            return vo;
        }).collect(Collectors.toList());
    }

    // 获取审批合同详情
    @Override
    public ApprovalPageDetailVo getApprovalContractDetail(Long contractId){
        ApprovalPageDetailVo vo=new ApprovalPageDetailVo();
        // 基础信息
        ContractMain contract=contractMapper.selectById(contractId);
        vo.setContractInfo(contract);

        // 审批记录
        List<ContractApprovalRecord> records=approveMapper.selectList(
                new LambdaQueryWrapper<ContractApprovalRecord>()
                        .eq(ContractApprovalRecord::getContractId,contractId)
                        .orderByAsc(ContractApprovalRecord::getApprovalTime)
        );
        vo.setApprovalRecords(records);

        // 协作人
        List<ContractCollaborator> collaborators = collaboratorService.getByContractId(contractId);
        List<CollaboratorVo> collaboratorVos = collaborators.stream()
                .map(c -> {
                    CollaboratorVo cv = new CollaboratorVo();
                    cv.setId(c.getUserId());
                    cv.setName(c.getUserName());
                    return cv;
                })
                .collect(Collectors.toList());
        vo.setCollaborators(collaboratorVos);
        return vo;
    }

    // 提交审批结果
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void submitApproveResult(ContractApproveDTO dto, String userName, Long userId){
        // 校验：如果通过但没有评语，补充评语“无意见”，如果驳回没有评语不允提交
        boolean isPass=dto.getAction().equals(ApprovalResultEnum.PASS.getCode());
        boolean isReject=dto.getAction().equals(ApprovalResultEnum.REJECT.getCode());

        if(!isPass && !isReject){
            throw new GlobalException("非法的审批动作");
        }

        String finalComment=dto.getComment();
        if(isReject && StringUtils.isBlank(finalComment)){
            throw new GlobalException("驳回必须填写审批意见");
        }

        if(isPass && StringUtils.isBlank(finalComment)){
            finalComment="无意见";
        }

        // 插入审批记录表
        ContractApprovalRecord record=new ContractApprovalRecord();
        record.setContractId(dto.getContractId());
        record.setApproverId(userId);
        record.setApproverName(userName);
        record.setApprovalResult(dto.getAction());
        record.setApprovalComment(finalComment);
        record.setApprovalTime(LocalDate.now());
        record.setTaskId(dto.getTaskId());
        approveMapper.insert(record);

        // 推进 Camunda 流程
        Map<String,Object> variables= new HashMap<>();
        // 通过的连线条件配置：${approved == true}
        // 驳回的连线条件配置：${approved == false}
        variables.put("approved",isPass);
        taskService.complete(dto.getTaskId(),variables);
    }

    /**
     * 根据合同内容确定审批人
     */
    private String getApproverByContent(ContractMain contract){
        return "123";
    }
}
