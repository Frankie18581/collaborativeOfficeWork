package com.kwkj.collaborativeoffice.base.annotation.ProjectManage;

import com.kwkj.collaborativeoffice.enums.projectManage.BusinessTypeEnum;

import java.lang.annotation.*;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ProjectManageLogAnnotation {
    BusinessTypeEnum businessType() default BusinessTypeEnum.REQUIREMENT; // 默认是添加
    // int targetType() default 0;
}
