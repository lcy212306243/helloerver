package com.stu.helloserver.common;

public enum ResultCode {
    // 通用状态码
    SUCCESS(200, "操作成功"),
    ERROR(500, "服务器内部错误"),

    // 用户相关业务状态码
    USER_HAS_EXISTED(4001, "该用户名已被注册"),
    USER_NOT_EXIST(4002, "该用户不存在"),
    PASSWORD_ERROR(4003, "账号或密码错误");

    private final Integer code;
    private final String message;

    ResultCode(Integer code, String message) {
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