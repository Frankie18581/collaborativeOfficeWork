package com.kwkj.collaborativeoffice.bean.vo.projectManage;

import lombok.Data;

@Data
public class ProjectManageTaskFollowVo {
    // 任务 ID
    private Long targetId;
    // 标题
    private String title;
    // 所属项目
    private String belowProject;
}
