package com.kwkj.collaborativeoffice.service.contract;

import com.kwkj.collaborativeoffice.bean.dto.contract.ContractApproveDTO;
import com.kwkj.collaborativeoffice.bean.vo.contract.ApprovalPageDetailVo;
import com.kwkj.collaborativeoffice.bean.vo.contract.PendingContractVo;

import java.util.List;

public interface ContractApproveService {
    // 提交合同到审批
    public void submitApproval(Long contractId,Long userId);

    // 获取待审批列表
    public List<PendingContractVo> getPendingList(Long userId);

    // 获取审批合同详情
    public ApprovalPageDetailVo getApprovalContractDetail(Long contractId);

    // 提交审批结果
    public void submitApproveResult(ContractApproveDTO dto,String userName,Long userId);
}
