package com.kwkj.collaborativeoffice.base;

import com.kwkj.collaborativeoffice.enums.HttpCode;
import lombok.Data;

/**
 * 统一响应对象
 */
@Data
public class RespBodyObj<T> {
    private Integer code;
    private String message;
    private T data;

    public RespBodyObj() {
    }

    public RespBodyObj(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static <T> RespBodyObj<T> ok() {
        return new RespBodyObj<>(HttpCode.SUCCESS.getCode(), HttpCode.SUCCESS.getMessage(), null);
    }

    public static <T> RespBodyObj<T> ok(T data) {
        return new RespBodyObj<>(HttpCode.SUCCESS.getCode(), HttpCode.SUCCESS.getMessage(), data);
    }

    public static <T> RespBodyObj<T> error(HttpCode httpCode) {
        return new RespBodyObj<>(httpCode.getCode(), httpCode.getMessage(), null);
    }

    public static <T> RespBodyObj<T> error(String message) {
        return new RespBodyObj<>(HttpCode.OPERATION_FAILED.getCode(), message, null);
    }

    public static <T> RespBodyObj<T> error(Integer code, String message) {
        return new RespBodyObj<>(code, message, null);
    }
}