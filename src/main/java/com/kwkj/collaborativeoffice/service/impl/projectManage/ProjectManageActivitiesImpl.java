package com.kwkj.collaborativeoffice.service.impl.projectManage;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.entity.project.ProjectManageLog;
import com.kwkj.collaborativeoffice.bean.entity.project.WorkSpace;
import com.kwkj.collaborativeoffice.bean.vo.projectManage.ProjectManageActivitiesVo;
import com.kwkj.collaborativeoffice.enums.projectManage.BusinessTypeEnum;
import com.kwkj.collaborativeoffice.mapper.projectManage.ProjectManageLogMapper;
import com.kwkj.collaborativeoffice.service.projectManage.ProjectManageActivitiesService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Service
public class ProjectManageActivitiesImpl extends BaseService<ProjectManageLogMapper, ProjectManageLog> implements ProjectManageActivitiesService {
    // 用来查空间详情
    @Resource
    private WorkSpaceImpl workSpaceService;

    @Override
    public List<ProjectManageActivitiesVo> getMyActivities(Long userId){
        if(userId==null){
            return new ArrayList<>();
        }
        // 查日志表
        LambdaQueryWrapper<ProjectManageLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProjectManageLog::getCreateBy,userId)
                .ge(ProjectManageLog::getCreateTime,LocalDateTime.now().minusMonths(1))
                .orderByDesc(ProjectManageLog::getCreateTime);
        List<ProjectManageLog> logs=this.list(wrapper);

        if(logs.isEmpty()){
            return new ArrayList<>();
        }

        // 批量预加载数据
        List<Long> spaceIds=logs.stream().map(ProjectManageLog::getWorkspaceId).filter(Objects::nonNull).distinct().toList();

        Map<Long,WorkSpace> spaceMap=new HashMap<>();
        if (!spaceIds.isEmpty()) {
            List<WorkSpace> spaces = workSpaceService.listByIds(spaceIds);
            if (spaces != null) {
                spaceMap.putAll(spaces.stream()
                        .collect(Collectors.toMap(WorkSpace::getId, ws -> ws)));
            }
        }

        // 转成 vo
        return logs.stream().map(log->{
            ProjectManageActivitiesVo vo=new ProjectManageActivitiesVo();
            vo.setTimeAgo(formatTimeAgo(log.getCreateTime()));

            Long wsId=log.getWorkspaceId();
            String spaceName="未知空间";
            if(wsId!=null && spaceMap.containsKey(wsId)){
                spaceName=spaceMap.get(wsId).getSpaceName();
            } else {
                spaceName="空间不存在";
            }
            vo.setWorkSpaceName(spaceName);

//            //String actionVerb = translateAction(log.getOperationType());
//            String actionVerb= OperationType.getDescByCode(log.getOperationType());
            Integer businessType = log.getBusinessType(); // 业务类型
            String businessName="";
            if(businessType != null){
                businessName = BusinessTypeEnum.getDescByCode(businessType);
            }
            vo.setBusinessAction(String.format("编辑了【%s】",businessName));
            vo.setContentDetail(log.getContentDetail());
            return vo;
        }).collect(Collectors.toList());
    }

    public String formatTimeAgo(Date createTime){
        if (createTime == null) {
            return "";
        }

        // 将 Date 转换为 LocalDateTime (使用系统默认时区)
        LocalDateTime time = LocalDateTime.ofInstant(createTime.toInstant(), ZoneId.systemDefault());
        LocalDateTime now = LocalDateTime.now();

        // 计算各个时间单位的差值
        long seconds = ChronoUnit.SECONDS.between(time, now);
        long minutes = ChronoUnit.MINUTES.between(time, now);
        long hours = ChronoUnit.HOURS.between(time, now);
        long days = ChronoUnit.DAYS.between(time, now);
        long weeks = ChronoUnit.WEEKS.between(time, now);

        if (seconds < 60) {
            // 小于1分钟：显示秒
            return seconds == 0 ? "刚刚" : seconds + "s前";
        } else if (minutes < 60) {
            // 1小时内：显示分钟
            return minutes + "min前";
        } else if (hours < 24) {
            // 24小时内（1天内）：显示小时
            return hours + "h前";
        } else if (weeks < 1) {
            // 超过1天，但不到1周：显示天
            return days + "天前";
        } else {
            // 超过1周：显示周
            return weeks + "周前";
        }
    }
}
