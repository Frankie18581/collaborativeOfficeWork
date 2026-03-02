package com.kwkj.collaborativeoffice.bean.dto.contract;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
public class ContractSaveDTO {
    // 用于获取是更新还是新增的合同
    private Long id;
    // 关联的模板 ID
    private Long templateId;
    // 合同名称
    @NotBlank(message = "合同名称不能为空")
    @Size(max=225,message = "合同名称不可超过225个字符")
    private String contractName;

    // 合同类型
    private String contractType;

    // 甲乙方
    private String partyA;
    private String partyB;

    // 总金额
    private BigDecimal totalAmount;

    // 开始/结束日期
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    // 合同描述
    @Size(max = 1000,message = "合同描述不可超过1000个字符")
    private String description;

    // todo:协作者

    // 保存模板的内容
    private Integer scope;
    private String categoryCode;

    // 协作人ID列表
    private List<Long> collaboratorIds;
    // 协作人姓名列表
    private List<String> collaboratorNames;
}
