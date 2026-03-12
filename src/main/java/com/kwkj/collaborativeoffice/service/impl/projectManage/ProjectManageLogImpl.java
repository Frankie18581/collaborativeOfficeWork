package com.kwkj.collaborativeoffice.service.impl.projectManage;

import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.entity.project.ProjectManageLog;
import com.kwkj.collaborativeoffice.mapper.projectManage.ProjectManageLogMapper;
import com.kwkj.collaborativeoffice.service.projectManage.ProjectManageLogService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class ProjectManageLogImpl extends BaseService<ProjectManageLogMapper, ProjectManageLog> implements ProjectManageLogService {
    @Resource
    private ProjectManageLogMapper LogMapper;

    @Override
    public boolean save(ProjectManageLog log) {
        return super.save(log);
    }
}
