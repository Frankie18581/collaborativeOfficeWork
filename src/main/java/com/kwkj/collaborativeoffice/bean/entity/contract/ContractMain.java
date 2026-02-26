package com.kwkj.collaborativeoffice.bean.entity.contract;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kwkj.collaborativeoffice.base.BaseBean;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_main")
public class ContractMain extends BaseBean {
    // 主键 ID
    @TableId(type= IdType.AUTO)
    private Long id;

    // 关联模板 ID
    @TableField("template_id")
    private Long templateId;

    // 合同编号
    @TableField("contract_code")
    private String contractCode;

    // 合同名称
    @TableField("contract_name")
    private String contractName;

    // 合同类型
    @TableField("contract_type")
    private String contractType;

    // 甲乙双方
    @TableField("party_a")
    private String partyA;
    @TableField("party_b")
    private String partyB;

    // 总金额
    @TableField("total_amount")
    private BigDecimal totalAmount;

    // 开始/结束 时间
    @TableField("start_date")
    private LocalDate startDate;
    @TableField("end_date")
    private LocalDate endDate;

    // 合同描述
    private String description;

    // 合同状态 状态：0-草稿，1-待审批，2-生效
    @TableField("status_code")
    private Integer statusCode;

    // 关联Camunda流程实例ID
    @TableField("process_instance_id")
    private String processInstanceId;
}
