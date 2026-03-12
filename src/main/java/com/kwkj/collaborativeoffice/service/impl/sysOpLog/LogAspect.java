package com.kwkj.collaborativeoffice.service.impl.sysOpLog;

import com.kwkj.collaborativeoffice.base.annotation.OperationLog;
import com.kwkj.collaborativeoffice.bean.entity.sysLog.SysOperationLog;
import com.kwkj.collaborativeoffice.service.sysOpLog.SysOperationLogService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Date;

// 切面类
@Aspect
@Component
@Slf4j
public class LogAspect{
    @Resource
    private SysOperationLogService logService;

    @Around("@annotation(opLog)")
    public Object around(ProceedingJoinPoint joinPoint, OperationLog opLog) throws Throwable{
        long startTime=System.currentTimeMillis();
        Object result=joinPoint.proceed();
        long endTime=System.currentTimeMillis();
        long costTime=endTime-startTime;
        try{
            saveLog(joinPoint,opLog,costTime);
        }catch (Exception e){
            log.error("操作日志记录异常",e);
        }

        return result;
    }

    public void saveLog(ProceedingJoinPoint joinPoint, OperationLog opLog, long costTime){
        ServletRequestAttributes attributes=(ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request=attributes.getRequest();

        // 获取当前用户逻辑
        // User user = SecurityUtil.getCurrentUser();
        Long userId=getCurrentUserId();
        String userName=getCurrentUserName();
        if(userId==null){
            userId=0L;
            userName="System";
        }

        // 解析参数
        String bizTitle=getMethodParamValue(joinPoint, opLog.bizTitleField());

        // 构建实体
        // --- 构建实体 ---
        SysOperationLog logEntity = new SysOperationLog();
        logEntity.setModule(opLog.module());
        logEntity.setSubModule("");
        logEntity.setCreateBy(userId);
        logEntity.setUserName(userName);
        logEntity.setOperationType(opLog.type());
        logEntity.setBizTitle(bizTitle);
        logEntity.setContentDetail(null);
        logEntity.setRequestIp(request.getRemoteAddr());
        logEntity.setRequestUrl(request.getRequestURI());
        logEntity.setCostTime((int) costTime);
        logEntity.setCreateTime(new Date());

        // --- 保存 ---
        logService.save(logEntity);
    }

    // 辅助：通过参数名获取值
    private String getMethodParamValue(ProceedingJoinPoint joinPoint, String paramName) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String[] paramNames = signature.getParameterNames();
        Object[] args = joinPoint.getArgs();

        for (int i = 0; i < paramNames.length; i++) {
            if (paramName.equals(paramNames[i])) {
                return args[i] != null ? args[i].toString() : "";
            }
        }
        return "";
    }

    private Long getCurrentUserId() {
        return 123L;
    }

    private String getCurrentUserName() {
        return "张三";
    }
}
