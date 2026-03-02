package com.kwkj.collaborativeoffice.bean.vo.contract;

import com.kwkj.collaborativeoffice.bean.entity.contract.ContractApprovalRecord;
import com.kwkj.collaborativeoffice.bean.entity.contract.ContractMain;
import lombok.Data;

import java.util.List;

@Data
public class ApprovalPageDetailVo {
    // 合同基础信息
    private ContractMain contractInfo;

    // 审批历史记录
    private List<ContractApprovalRecord> approvalRecords;

    // 协作人列表
    private List<CollaboratorVo> collaborators;
}
