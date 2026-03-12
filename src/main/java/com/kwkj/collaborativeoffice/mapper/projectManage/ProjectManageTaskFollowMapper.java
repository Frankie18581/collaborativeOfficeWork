package com.kwkj.collaborativeoffice.mapper.projectManage;

import com.kwkj.collaborativeoffice.base.BaseDao;
import com.kwkj.collaborativeoffice.bean.entity.project.TaskUserFollow;
import com.kwkj.collaborativeoffice.bean.vo.projectManage.ProjectManageTaskFollowVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProjectManageTaskFollowMapper extends BaseDao<TaskUserFollow> {
    List<ProjectManageTaskFollowVo> getUserTaskFollow(Long userId);
}
