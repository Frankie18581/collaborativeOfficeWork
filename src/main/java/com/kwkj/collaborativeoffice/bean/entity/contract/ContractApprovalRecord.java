package com.kwkj.collaborativeoffice.bean.entity.contract;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kwkj.collaborativeoffice.base.BaseBean;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_approval_record")
public class ContractApprovalRecord extends BaseBean {
    @TableId(type= IdType.AUTO)
    private Long id;

    // 关联合同 ID
    @TableField("contract_id")
    private Long contractId;

    // 审批人 ID
    @TableField("approver_id")
    private Long approverId;

    // 审批人姓名
    @TableField("approver_name")
    private String approverName;

    // 审批结果 2通过，3已驳回
    @TableField("approval_result")
    private Integer approvalResult;

    // 审批意见
    @TableField("approval_comment")
    private String approvalComment;

    // 审批时间
    @TableField("approval_time")
    private LocalDate approvalTime;

    // Camunda任务ID
    @TableField("task_id")
    private String taskId;
}
