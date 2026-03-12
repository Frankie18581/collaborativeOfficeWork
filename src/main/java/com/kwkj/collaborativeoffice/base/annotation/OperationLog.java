package com.kwkj.collaborativeoffice.base.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface OperationLog {
    String module() default ""; // 例如 PROJECT
    String type() default ""; // 例如 “ADD” “EDIT”
    String bizTitleField() default "bizTitle"; // 方法参数中哪个是标题
}
