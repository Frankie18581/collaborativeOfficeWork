package com.kwkj.collaborativeoffice.service.projectManage;

import com.kwkj.collaborativeoffice.bean.dto.projectManage.ProjectManageTaskDto;
import com.kwkj.collaborativeoffice.bean.vo.projectManage.ProjectManageTaskVo;

import java.util.List;


public interface ProjectManageTaskService {
    List<ProjectManageTaskVo> getProjectManageTaskBySearch(ProjectManageTaskDto queryDto, Long userId);
}
