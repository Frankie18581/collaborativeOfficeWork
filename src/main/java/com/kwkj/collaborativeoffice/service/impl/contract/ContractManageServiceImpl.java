package com.kwkj.collaborativeoffice.service.impl.contract;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.base.PageResult;
import com.kwkj.collaborativeoffice.bean.dto.contract.QueryDTO;
import com.kwkj.collaborativeoffice.bean.entity.contract.ContractApprovalRecord;
import com.kwkj.collaborativeoffice.bean.entity.contract.ContractMain;
import com.kwkj.collaborativeoffice.bean.vo.contract.ContractManageVo;
import com.kwkj.collaborativeoffice.enums.contract.ContractStatusEnum;
import com.kwkj.collaborativeoffice.mapper.contract.ContractApproveMapper;
import com.kwkj.collaborativeoffice.mapper.contract.ContractMapper;
import com.kwkj.collaborativeoffice.service.contract.ContractManageService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ContractManageServiceImpl extends BaseService<ContractMapper, ContractMain> implements ContractManageService {
    @Resource
    private ContractMapper contractMapper;
    @Resource
    private ContractApproveMapper contractApproveMapper;

    @Override
    // 根据用户ID和查询条件,获取所有“已通过”的合同
    public PageResult<ContractManageVo> getContractList(QueryDTO query, Long userId){
        LambdaQueryWrapper<ContractMain> wrapper=new LambdaQueryWrapper<>();
        // 判断非空和非空白字符串
        // 模糊查询
        // 合同编号
        wrapper.like(StringUtils.hasText(query.getContractCode()), ContractMain::getContractCode, query.getContractCode());
        // 合同类型
        wrapper.like(StringUtils.hasText(query.getContractType()), ContractMain::getContractType, query.getContractType());
        // 合同名称
        wrapper.like(StringUtils.hasText(query.getContractName()), ContractMain::getContractName, query.getContractName());
        // 甲方乙方
        wrapper.like(StringUtils.hasText(query.getPartyA()), ContractMain::getPartyA, query.getPartyA());
        wrapper.like(StringUtils.hasText(query.getPartyB()), ContractMain::getPartyB, query.getPartyB());
        // 审批人
        if (StringUtils.hasText(query.getApproveUserName())) {
            wrapper.apply("id IN (SELECT contract_id FROM contract_approval_record WHERE approver_name LIKE {0})",
                    "%" + query.getApproveUserName() + "%");
        }
        // 开始/结束日期
        wrapper.eq(query.getStartDate()!=null, ContractMain::getStartDate, query.getStartDate());
        wrapper.eq(query.getEndDate()!=null, ContractMain::getEndDate, query.getEndDate());
        // 状态
        wrapper.eq(query.getStatusCode()!=null, ContractMain::getStatusCode, query.getStatusCode());

        // 排序逻辑
        wrapper.orderByDesc(ContractMain::getCreateTime);
        // 分页查询
        Page<ContractMain> pageParam=buildPage(query.getCurrent(),query.getSize());
        //Page<ContractMain> entityPage=baseMapper.selectPage(pageParam,wrapper);
        Page<ContractMain> entityPage=baseMapper.selectPage(buildPage(query.getCurrent(),query.getSize()),wrapper);
        Page<ContractManageVo> voPage=toTargetPage(ContractManageVo.class,entityPage);

        List<ContractManageVo> voList=voPage.getRecords();

        if(CollectionUtils.isEmpty(voList)){
            return new PageResult<>(voList,voPage.getTotal());
        }

        // 状态
        // 创建人姓名
        // 部门
        // 审批人
        Set<Long> createUserIds=voList.stream().map(ContractManageVo::getCreateBy).filter(Objects::nonNull).collect(Collectors.toSet());
        Set<Long> contractIds=voList.stream().map(ContractManageVo::getId).collect(Collectors.toSet());
        // 批量查询创始人姓名
        Map<Long,String> userMap=new HashMap<>();
        if(!createUserIds.isEmpty()){
            userMap=createUserIds.stream().collect(Collectors.toMap(
                    id->id,
                    id->"123"
            ));
        }
        // 批量查询审批人
        Map<Long,String> approverMap=new HashMap<>();
        if(!contractIds.isEmpty()){
            List<ContractApprovalRecord> records=contractApproveMapper.selectList(
                    new LambdaQueryWrapper<ContractApprovalRecord>().in(ContractApprovalRecord::getContractId,contractIds)
            );
            // 按照合同ID分组，将审批人姓名用逗号拼接
            approverMap=records.stream()
                    .filter(r->StringUtils.hasText(r.getApproverName()))
                    .collect(Collectors.groupingBy(ContractApprovalRecord::getContractId,Collectors.mapping(ContractApprovalRecord::getApproverName,Collectors.joining(","))
                    ));
        }

        for(ContractManageVo vo:voList){
            vo.setCreateUserName(userMap.get(vo.getCreateBy()));
            vo.setApprover(approverMap.get(vo.getId()));
            vo.setStatusDesc(ContractStatusEnum.getDescByCode(vo.getStatusCode()));
        }
        return new PageResult<>(voList,voPage.getTotal());
    }
}
