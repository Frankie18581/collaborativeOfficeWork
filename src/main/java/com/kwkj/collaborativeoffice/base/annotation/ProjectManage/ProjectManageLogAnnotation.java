package com.kwkj.collaborativeoffice.base.annotation.ProjectManage;

import com.kwkj.collaborativeoffice.enums.projectManage.BusinessType;

import java.lang.annotation.*;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ProjectManageLogAnnotation {
    BusinessType businessType() default BusinessType.REQUIREMENT; // 默认是添加
    // int targetType() default 0;
}
