package com.kwkj.collaborativeoffice.service.impl.projectManage;

import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.vo.projectManage.ProjectManageTaskFollowVo;
import com.kwkj.collaborativeoffice.mapper.projectManage.ProjectManageTaskFollowMapper;
import com.kwkj.collaborativeoffice.bean.entity.project.TaskUserFollow;
import com.kwkj.collaborativeoffice.service.projectManage.ProjectManageTaskFollowService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectManageTaskFollowImpl extends BaseService<ProjectManageTaskFollowMapper,TaskUserFollow> implements ProjectManageTaskFollowService {
    @Resource
    private ProjectManageTaskFollowMapper taskFollowMapper;

    // 获取用户的所有关注内容
    @Override
    public List<ProjectManageTaskFollowVo> getUserTaskFollow(Long userId){
        return taskFollowMapper.getUserTaskFollow(userId);
    }

    // todo：操作：取消关注？关注？
}
