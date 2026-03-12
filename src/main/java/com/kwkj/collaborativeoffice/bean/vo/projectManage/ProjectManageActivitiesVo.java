package com.kwkj.collaborativeoffice.bean.vo.projectManage;

import lombok.Data;

@Data
public class ProjectManageActivitiesVo {
    // 行为描述
    private String actionDesc;
    // “需求”“项目”这种类型名
    private String bizTitle;
    // 相对时间
    private String timeAgo;
    // 空间名称
    private String workSpaceName;
    // 具体内容 详情
    private String contentDetail;
}
