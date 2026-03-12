package com.kwkj.collaborativeoffice.service.impl.projectManage;

import com.kwkj.collaborativeoffice.base.annotation.ProjectManage.ProjectManageLogAnnotation;
import com.kwkj.collaborativeoffice.bean.entity.project.ProjectManageLog;
import com.kwkj.collaborativeoffice.service.projectManage.ProjectManageLogService;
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

import java.lang.reflect.Field;
import java.util.Date;

// 切面类
@Aspect
@Component
@Slf4j
public class ProjectManageLogAspect {
    @Resource
    private ProjectManageLogService projectManageLogService;

    @Around("@annotation(opLog)")
    public Object around(ProceedingJoinPoint joinPoint, ProjectManageLogAnnotation opLog) throws Throwable{
        long startTime=System.currentTimeMillis();
        Object result;
        try{
            result=joinPoint.proceed();
        }catch (Throwable e){
            throw e;
        }finally {
            long endTime=System.currentTimeMillis();
            long costTime=endTime-startTime;
            try{
                saveLog(joinPoint,opLog,costTime);
            }catch (Exception e){
                log.error("操作日志记录异常",e);
            }
        }
        return result;
    }

    public void saveLog(ProceedingJoinPoint joinPoint, ProjectManageLogAnnotation opLog, long costTime){
        ServletRequestAttributes attributes=(ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            return;
        }
        HttpServletRequest request=attributes.getRequest();

        // 获取当前用户逻辑
        // User user = SecurityUtil.getCurrentUser();
        Long userId=getCurrentUserId();
        if(userId==null){
            userId=0L;
        }

        // 提取：workspaceId,docName
        ExtractedData data = extractBusinessDataFromArgs(joinPoint.getArgs());
        ProjectManageLog logEntity = new ProjectManageLog();
        logEntity.setWorkspaceId(data.workspaceId);
        logEntity.setDocName(data.docName);
        logEntity.setTargetType(opLog.targetType());
        logEntity.setOperationType(convertOpTypeToInt(opLog.type()));

        logEntity.setContentDetail(null);
        logEntity.setRequestIp(request.getRemoteAddr());
        logEntity.setRequestUrl(request.getRequestURI());
        logEntity.setCostTime((int) costTime);

        logEntity.setCreateBy(userId);
        logEntity.setCreateTime(new Date());

        // --- 保存 ---
        projectManageLogService.save(logEntity);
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

    /**
     * 通过反射从参数数组中提取workspaceId和docName
     */
    private ExtractedData extractBusinessDataFromArgs(Object[] args){
        ExtractedData data=new ExtractedData();
        if (args == null) return data;

        for (Object arg : args) {
            if (arg == null) continue;

            Class<?> clazz = arg.getClass();

            // 跳过基础类型和 Spring 内置对象，只处理 DTO/VO 对象
            if (isPrimitiveOrCommon(arg)) continue;

            // 尝试获取 workspaceId
            if (data.workspaceId == null) {
                data.workspaceId = getFieldValueAsLong(arg, "workspaceId");
                // 有时候可能叫 projectId 或 spaceId，可根据需要扩展
                if (data.workspaceId == null) {
                    data.workspaceId = getFieldValueAsLong(arg, "projectId");
                }
            }

            // 尝试获取文档/文件夹名称
            if (data.docName == null || data.docName.isEmpty()) {
                // 优先级：fileName > folderName > docName > name > title
                String name = getFieldValueAsString(arg, "fileName");
                if (name == null || name.isEmpty()) name = getFieldValueAsString(arg, "folderName");
                if (name == null || name.isEmpty()) name = getFieldValueAsString(arg, "docName");
                if (name == null || name.isEmpty()) name = getFieldValueAsString(arg, "name");

                if (name != null && !name.isEmpty()) {
                    data.docName = name;
                }
            }

            // 如果都找到了，可以提前退出循环
            if (data.workspaceId != null && data.docName != null && !data.docName.isEmpty()) {
                break;
            }
        }
        return data;
    }

    private static class ExtractedData{
        Long workspaceId;
        String docName;
    }

    // 反射获取 Long 类型字段
    private Long getFieldValueAsLong(Object obj, String fieldName) {
        try {
            Field field = findField(obj.getClass(), fieldName);
            if (field != null) {
                field.setAccessible(true);
                Object value = field.get(obj);
                if (value instanceof Number) {
                    return ((Number) value).longValue();
                } else if (value != null) {
                    return Long.parseLong(value.toString());
                }
            }
        } catch (Exception e) {
            // 忽略反射异常
        }
        return null;
    }

    // 反射获取 String 类型字段
    private String getFieldValueAsString(Object obj, String fieldName) {
        try {
            Field field = findField(obj.getClass(), fieldName);
            if (field != null) {
                field.setAccessible(true);
                Object value = field.get(obj);
                return value != null ? value.toString() : null;
            }
        } catch (Exception e) {
            // 忽略
        }
        return null;
    }

    // 递归查找字段（支持父类）
    private Field findField(Class<?> clazz, String fieldName) {
        if (clazz == null || clazz == Object.class) return null;
        try {
            return clazz.getDeclaredField(fieldName);
        } catch (NoSuchFieldException e) {
            return findField(clazz.getSuperclass(), fieldName);
        }
    }

    // 判断是否为基础类型或不需要处理的类型
    private boolean isPrimitiveOrCommon(Object obj) {
        return obj instanceof String ||
                obj instanceof Number ||
                obj instanceof Boolean ||
                obj instanceof Character ||
                obj instanceof HttpServletRequest ||
                obj.getClass().getName().startsWith("java.") ||
                obj.getClass().getName().startsWith("jakarta.");
    }

    // 转换枚举或自定义类型到 int (根据你的 OperationType 定义调整)
    private int convertOpTypeToInt(Object typeObj) {
        if (typeObj instanceof Integer) {
            return (Integer) typeObj;
        }
        // 如果 OperationType 是枚举，这里需要转换，例如：
        // if (typeObj instanceof OperationType) { return ((OperationType) typeObj).getCode(); }
        // 假设默认 ADD=0, EDIT=1, DELETE=2
        return 0;
    }

    private Long getCurrentUserId() {
        return 123L;
    }

    private String getCurrentUserName() {
        return "张三";
    }
}
