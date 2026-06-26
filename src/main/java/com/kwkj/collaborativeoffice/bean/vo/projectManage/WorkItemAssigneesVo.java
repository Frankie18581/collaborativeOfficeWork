package com.kwkj.collaborativeoffice.bean.vo.projectManage;

import lombok.Data;

@Data
public class WorkItemAssigneesVo {
    // id
    private Long userId;
    // 姓名
    private String userName;
    // 头像
    private String avatar;
    // 是否收藏
    private Boolean isStarred;

    // 部门、职位 等
}
