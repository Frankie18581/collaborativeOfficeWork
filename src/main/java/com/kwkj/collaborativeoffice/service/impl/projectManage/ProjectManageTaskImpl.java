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
    public List<ProjectManageTaskVo> getProjectManageTaskBySearch(ProjectManageTaskDto queryDto, Long userId){
        LocalDateTime beginTime=null;
        LocalDateTime endTime=null;
        Boolean isExpiredSearch=false;

        // 时间预处理
        if(queryDto.getDueTimeType()!=null){
            LocalDateTime now=LocalDateTime.now();
            switch (queryDto.getDueTimeType()){
                case 0:// 今天
                    beginTime=now.with(LocalTime.MIN);
                    endTime=now.with(LocalTime.MAX);
                    break;
                case 1:// 本周
                    beginTime=now.with(LocalTime.MIN);
                    endTime=now.with(java.time.temporal.TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY)).with(LocalTime.MAX);
                    break;
                case 2:// 已过期
                    endTime=now;
                    isExpiredSearch=true;
                    break;
                default:
                    break;
            }
        }
        // 执行Join查询
        List<ProjectManageTaskVo> result=taskMapper.getProjectManageTask(queryDto,userId,beginTime,endTime,isExpiredSearch);
        return result;
    }
}
