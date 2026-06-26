package com.kwkj.collaborativeoffice.bean.dto.projectManage;

import lombok.Data;

import java.util.List;

@Data
public class ProjectManageTaskDto {
    // 项目空间
    // private String spaceName;
    private Long spaceId;
    // 业务类型
    private List<Integer> businessType;
    // 截止时间
    // 0今天 1本周 2已过期 3其他
    private List<Integer> dueTimeType;
}
