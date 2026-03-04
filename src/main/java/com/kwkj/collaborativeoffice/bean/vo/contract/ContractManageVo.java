package com.kwkj.collaborativeoffice.bean.vo.contract;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class ContractManageVo {
    // 合同编号
    private String contractCode;
    // 合同类型
    private String contractType;
    // 合同名称
    private String contractName;
    // 甲方 乙方
    private String partyA;
    private String partyB;
    // 起草部门
    private String department;
    // 金额总额
    private BigDecimal totalAmount;
    // 状态
    private String status;
    // 开始时间 结束时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm",timezone = "GMT+8")
    private Date startTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm",timezone = "GMT+8")
    private Date endTime;
    // 起草人
    private String createUserName;
    // 审批人
    // todo:应该改成数组？容纳很多的审批人和部门
    private String approver;
}
