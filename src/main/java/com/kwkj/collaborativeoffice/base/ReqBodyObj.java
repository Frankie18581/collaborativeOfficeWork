package com.kwkj.collaborativeoffice.base;

import lombok.Data;

/**
 * 请求对象基类
 */
@Data
public class ReqBodyObj<T> {
    private Integer current;
    private Integer size;
    private T data;
}