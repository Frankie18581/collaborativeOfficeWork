package com.kwkj.collaborativeoffice.bean.vo.contract;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
// 向前端返回合同详细信息
public class ContractDetailVo {
    private Long id;
    private Long templateId;
    private String contractCode;
    private String contractName;
    private String contractType;
    private String partyA;
    private String partyB;
    private BigDecimal totalAmount;
    private LocalDate startDate;
    private LocalDate endDate;
    private String description;

    // 状态：0-草稿，1-待审批，2-生效，3-已驳回
    private Integer statusCode;
    // 可能需要：创建人姓名和时间
}
