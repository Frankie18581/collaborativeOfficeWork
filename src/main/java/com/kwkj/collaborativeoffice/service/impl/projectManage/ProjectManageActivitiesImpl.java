package com.kwkj.collaborativeoffice.service.impl.projectManage;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.entity.project.WorkSpace;
import com.kwkj.collaborativeoffice.bean.entity.sysLog.SysOperationLog;
import com.kwkj.collaborativeoffice.bean.vo.projectManage.ProjectManageActivitiesVo;
import com.kwkj.collaborativeoffice.mapper.sysOperationLog.SysOperationLogMapper;
import com.kwkj.collaborativeoffice.service.impl.sysOpLog.SysOperationLogImpl;
import com.kwkj.collaborativeoffice.service.projectManage.ProjectManageActivitiesService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Service
public class ProjectManageActivitiesImpl extends BaseService<SysOperationLogMapper, SysOperationLog> implements ProjectManageActivitiesService {
    @Resource
    private SysOperationLogImpl logService;

    // 用来查空间详情
    @Resource
    private WorkSpaceImpl workSpaceService;

    @Override
    public List<ProjectManageActivitiesVo> getMyActivities(Long userId){
        // 查日志表
        List<SysOperationLog> logs=logService.list(
                new LambdaQueryWrapper<SysOperationLog>()
                        .eq(SysOperationLog::getCreateBy,userId)
                        .ge(SysOperationLog::getCreateTime,LocalDateTime.now().minusMonths(1))
                        .orderByDesc(SysOperationLog::getCreateTime)
        );

        if(logs.isEmpty()){
            return new ArrayList<>();
        }

        // 批量预加载数据
        List<String> spaceIds=logs.stream().map(SysOperationLog::getBizId).filter(Objects::nonNull).distinct().toList();
        // 取spaceName
        Map<String,WorkSpace> spaceMap=new HashMap<>();
        if (!spaceIds.isEmpty()) {
            try {
                List<Long> longIds = spaceIds.stream().map(Long::valueOf).toList();
                List<WorkSpace> spaces = workSpaceService.listByIds(longIds);

//                spaceMap = spaces.stream()
//                        .collect(Collectors.toMap(
//                                ws -> ws.getId().toString(), // Key: ID转字符串
//                                ws -> ws                     // Value: 对象本身
//                        ));
                spaces.forEach(ws ->
                        spaceMap.put(ws.getId().toString(), ws)
                );
            } catch (NumberFormatException e) {
                // 防止 bizId 中有非数字字符导致 Long.valueOf 报错
                e.printStackTrace();
            }
        }

        // 转成 vo
        return logs.stream().map(log->{
            ProjectManageActivitiesVo vo=new ProjectManageActivitiesVo();
            vo.setTimeAgo(formatTimeAgo(log.getCreateTime()));

            String spaceName="未命名空间";
            WorkSpace ws=spaceMap.get(log.getBizId());
            if(ws!=null){
                spaceName=ws.getSpaceName();
            }else {
                spaceName=log.getBizTitle()!=null?log.getBizTitle()+"（已删除）":"已删除的空间";
            }
            vo.setWorkSpaceName(spaceName);

            String action=translateAction(log.getOperationType());
            String targetType=log.getBizTitle(); // 例如 需求
            String targetName=log.getContentDetail(); // 例如 医生排班首页原型图
            if(targetName==null || targetName.isEmpty()){
                targetName=targetType;
                targetType="内容";
            }
            vo.setActionDesc(String.format("%s了【%s】",action,targetType));
            vo.setContentDetail(targetName);
            return vo;
        }).collect(Collectors.toList());
    }

    private String translateAction(String type) {
        if (type == null) return "操作";
        return switch (type) {
            case "ADD" -> "新增";
            case "EDIT" -> "修改";
            case "DELETE" -> "删除";
            default -> "操作";
        };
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
            return seconds == 0 ? "刚刚" : seconds + "秒前";
        } else if (minutes < 60) {
            // 1小时内：显示分钟
            return minutes + "分钟前";
        } else if (hours < 24) {
            // 24小时内（1天内）：显示小时
            return hours + "小时前";
        } else if (weeks < 1) {
            // 超过1天，但不到1周：显示天
            return days + "天前";
        } else {
            // 超过1周：显示周
            return weeks + "周前";
        }
    }
}
