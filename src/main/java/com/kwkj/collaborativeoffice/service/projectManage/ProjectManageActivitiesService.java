package com.kwkj.collaborativeoffice.service.projectManage;

import com.kwkj.collaborativeoffice.bean.vo.projectManage.ProjectManageActivitiesVo;

import java.util.List;

public interface ProjectManageActivitiesService {
    List<ProjectManageActivitiesVo> getMyActivities(Long userId);
}
