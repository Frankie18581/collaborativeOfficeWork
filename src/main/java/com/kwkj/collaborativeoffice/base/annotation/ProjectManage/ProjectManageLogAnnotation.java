package com.kwkj.collaborativeoffice.base.annotation.ProjectManage;

import com.kwkj.collaborativeoffice.enums.projectManage.OperationType;

import java.lang.annotation.*;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ProjectManageLogAnnotation {
    OperationType type() default OperationType.ADD; // 默认是添加
    int targetType() default 0;
}
