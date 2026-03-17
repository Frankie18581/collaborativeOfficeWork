package com.kwkj.collaborativeoffice.service.impl.projectManage;

import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.entity.project.WorkSpace;
import com.kwkj.collaborativeoffice.bean.vo.projectManage.WorkSpaceVo;
import com.kwkj.collaborativeoffice.mapper.projectManage.WorkSpaceMapper;
import com.kwkj.collaborativeoffice.service.projectManage.WorkSpaceService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkSpaceImpl extends BaseService<WorkSpaceMapper, WorkSpace> implements WorkSpaceService {
    @Resource
    private WorkSpaceMapper workSpaceMapper;

    @Override
    public List<WorkSpaceVo> getUserWorkSpace(Long userId){
        List<WorkSpace> allEntities = this.list();
        return toTargetList(WorkSpaceVo.class,allEntities);
    }
}
