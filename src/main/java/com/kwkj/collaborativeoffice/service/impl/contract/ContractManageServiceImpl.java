package com.kwkj.collaborativeoffice.service.impl.contract;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.dto.contract.QueryDTO;
import com.kwkj.collaborativeoffice.bean.entity.contract.ContractMain;
import com.kwkj.collaborativeoffice.bean.vo.contract.ContractManageVo;
import com.kwkj.collaborativeoffice.mapper.contract.ContractMapper;
import com.kwkj.collaborativeoffice.service.contract.ContractManageService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class ContractManageServiceImpl extends BaseService<ContractMapper, ContractMain> implements ContractManageService {
    @Resource
    private ContractMapper contractMapper;

    @Override
    // 根据用户ID和查询条件,获取所有“已通过”的合同
    public List<ContractManageVo> getPassContract(QueryDTO query, Long userId){
        LambdaQueryWrapper<ContractMain> wrapper=new LambdaQueryWrapper<>();
        // 判断非空和非空白字符串
        // 模糊查询
        // 合同编号
        wrapper.like(
                StringUtils.hasText(query.getContractCode()),
                ContractMain::getContractCode,
                query.getContractCode()
        );
        // 合同类型
        wrapper.like(
                StringUtils.hasText(query.getContractType()),
                ContractMain::getContractType,
                query.getContractType()
        );
        // 合同名称
        wrapper.like(
                StringUtils.hasText(query.getContractName()),
                ContractMain::getContractName,
                query.getContractName()
        );
        // 甲方乙方
        wrapper.like(
                StringUtils.hasText(query.getPartyA()),
                ContractMain::getPartyA,
                query.getPartyA()
        );
        wrapper.like(
                StringUtils.hasText(query.getPartyB()),
                ContractMain::getPartyB,
                query.getPartyB()
        );
        // 审批人
        if (StringUtils.hasText(query.getApproveUserName())) {
            wrapper.apply("id IN (SELECT contract_id FROM contract_approval_record WHERE approver_name LIKE {0})",
                    "%" + query.getApproveUserName() + "%");
        }
        // 开始/结束日期
        wrapper.eq(query.getStartDate()!=null,
                ContractMain::getStartDate,
                query.getStartDate());
        wrapper.eq(query.getEndDate()!=null,
                ContractMain::getEndDate,
                query.getEndDate());
        // 状态
        wrapper.eq(query.getStatusCode()!=null,
                ContractMain::getStatusCode,
                query.getStatusCode()
        );

        // 排序逻辑
        wrapper.orderByDesc(ContractMain::getCreateTime);
        // 分页查询
        List<ContractMain> entityList=baseMapper.selectList(wrapper);
        // entity转vo
        return toTargetList(ContractManageVo.class,entityList);
    }
}
