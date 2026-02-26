package com.kwkj.collaborativeoffice.bean.dto.contract;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ContractApproveDTO {
    @NotNull(message="合同ID不能为空")
    private Long contractId;

    @NotBlank(message="任务ID不能为空")
    private String taskId;

    @NotNull(message = "审批动作不能为空(2-通过，3-驳回)")
    private Integer action; // 对应 ApprovalResultEnum

    // 审批意见
    private String comment;
}
