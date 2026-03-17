package com.kwkj.collaborativeoffice.service.impl.projectManage;

import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.dto.projectManage.ProjectManageTaskDto;
import com.kwkj.collaborativeoffice.bean.entity.project.ProjectManageTask;
import com.kwkj.collaborativeoffice.bean.vo.projectManage.ProjectManageTaskVo;
import com.kwkj.collaborativeoffice.service.projectManage.ProjectManageTaskService;
import com.kwkj.collaborativeoffice.mapper.projectManage.ProjectManageTaskMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class ProjectManageTaskImpl extends BaseService<ProjectManageTaskMapper, ProjectManageTask> implements ProjectManageTaskService {

    @Resource
    private ProjectManageTaskMapper taskMapper;

    @Override
    public List<ProjectManageTaskVo> getProjectManageTaskBySearch(ProjectManageTaskDto queryDto, Long userId) {
        List<ProjectManageTaskVo> result = taskMapper.getProjectManageTask(queryDto, userId);

        return result;
    }
}
