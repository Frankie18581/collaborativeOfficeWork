package com.kwkj.collaborativeoffice.bean.vo.contract;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

@Data
public class ContractManageVo {
    private Long id; // 合同ID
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
    private Integer statusCode;
    private String statusDesc;
    // 开始时间 结束时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm",timezone = "GMT+8")
    private LocalDate startDate;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm",timezone = "GMT+8")
    private LocalDate endDate;
    // 起草人
    private String createUserName;
    private Long createBy; // ID
    // 审批人
    // todo:应该改成数组？容纳很多的审批人和部门
    private String approver;
}
