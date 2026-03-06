package com.kwkj.collaborativeoffice.bean.dto.contract;

import com.kwkj.collaborativeoffice.base.BasePageDto;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
public class QueryDTO extends BasePageDto {
    // 合同名称
    private String contractName;
    // 合同编号
    private String contractCode;
    // 用户ID
    private Long userId;

    // 合同状态
    private Integer statusCode;
    // 合同分类编码
    private String contractType;
    // 甲方乙方
    private String partyA;
    private String partyB;
    // 日期
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date startDate;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date endDate;

    // 审核人姓名
    private String approveUserName;
}
