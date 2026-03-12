package com.kwkj.collaborativeoffice.mapper.projectManage;

import com.kwkj.collaborativeoffice.base.BaseDao;
import com.kwkj.collaborativeoffice.bean.entity.project.ProjectManageTask;
import com.kwkj.collaborativeoffice.bean.vo.projectManage.ProjectManageTaskVo;
import com.kwkj.collaborativeoffice.bean.dto.projectManage.ProjectManageTaskDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface ProjectManageTaskMapper extends BaseDao<ProjectManageTask> {
    List<ProjectManageTaskVo> getProjectManageTask(
            @Param("query") ProjectManageTaskDto queryDto,
            @Param("userId") Long userId,
            @Param("beginTime")LocalDateTime beginTime,
            @Param("ednTime") LocalDateTime endTime,
            @Param("isExpiredSearch") Boolean isExpiredSearch);
}
