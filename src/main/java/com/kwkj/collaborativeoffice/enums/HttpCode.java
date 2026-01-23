package com.kwkj.collaborativeoffice.enums;

/**
 * HTTP状态码枚举
 */
public enum HttpCode {
    SUCCESS(200, "操作成功"),
    CREATED(201, "创建成功"),
    ACCEPTED(202, "请求已接受"),
    NO_CONTENT(204, "无内容"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未授权"),
    FORBIDDEN(403, "禁止访问"),
    NOT_FOUND(404, "资源不存在"),
    METHOD_NOT_ALLOWED(405, "方法不允许"),
    CONFLICT(409, "资源冲突"),
    UNPROCESSABLE_ENTITY(422, "请求格式正确，但语义错误"),
    INTERNAL_SERVER_ERROR(500, "服务器内部错误"),
    SERVICE_UNAVAILABLE(503, "服务不可用"),
    
    // 业务状态码
    OPERATION_FAILED(1001, "操作失败"),
    DATA_NOT_EXIST(1002, "数据不存在"),
    DATA_ALREADY_EXISTS(1003, "数据已存在"),
    PARAMETER_ERROR(1004, "参数错误"),
    LOGIN_FAILED(1005, "登录失败"),
    TOKEN_EXPIRED(1006, "令牌已过期"),
    TOKEN_INVALID(1007, "令牌无效"),
    PERMISSION_DENIED(1008, "权限不足"),
    USER_NOT_EXIST(1009, "用户不存在"),
    PASSWORD_ERROR(1010, "密码错误");

    private final Integer code;
    private final String message;

    HttpCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}