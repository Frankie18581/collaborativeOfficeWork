package com.kwkj.collaborativeoffice.bean.vo.projectManage;

import lombok.Data;

@Data
public class ProjectManageActivitiesVo {
    // 行为描述:改成全是编辑
//    private String actionDesc;
    // “需求”“项目”这种类型名：改成业务类型
    //private String bizTitle;
    // 编辑了xxx
    private String businessAction;
    // 相对时间
    private String timeAgo;
    // 空间名称
    private String workSpaceName;
    // 修改的文件
    private String contentDetail;
}
