package com.kwkj.collaborativeoffice.bean.dto.projectManage;

import lombok.Data;

@Data
public class ProjectManageTaskDto {
    // 项目空间
    private Long spaceId;
    // 业务类型
    private Integer taskType;
    // 截止时间
    // 0今天 1本周 2已过期 3其他
    private Integer dueTimeType;
}
