package com.kwkj.collaborativeoffice.bean.vo.projectManage;

import lombok.Data;

@Data
public class ProjectManageTaskVo {
    // 标题
    private String title;
    // 完成状态
    private Integer completeStatus;
    // 所属项目
    private String parentProject;
    // 截止时间
    private String dueTime;
    // 优先级
    private Integer priority;
}
