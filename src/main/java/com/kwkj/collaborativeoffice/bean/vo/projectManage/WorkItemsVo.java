package com.kwkj.collaborativeoffice.bean.vo.projectManage;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class WorkItemsVo {
    private Long title; // 工作事项标题
    private Integer flowStatus;  // 流程状态
    private Integer priority;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "Asia/Shanghai")
    private LocalDate expectedEndDate;

    private List<WorkItemAssigneesVo> assigneesList;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "Asia/Shanghai")
    private LocalDate createTime;
}
