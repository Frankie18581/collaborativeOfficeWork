package com.kwkj.collaborativeoffice.service.projectManage;

import com.kwkj.collaborativeoffice.bean.vo.projectManage.ProjectManageTaskFollowVo;

import java.util.List;

public interface ProjectManageTaskFollowService {
    List<ProjectManageTaskFollowVo> getUserTaskFollow(Long userId);
}
