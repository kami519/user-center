package com.formal.common;

import lombok.Data;

import java.io.Serializable;

/**
 * 通用响应类
 * 讲解：前后端分离，所有接口都返回这个对象
 */
@Data
public class Result<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    private int code;       // 状态码：0-成功，其他-失败
    private T data;         // 返回的数据
    private String message; // 提示信息

    // 构造函数私有，通过静态方法创建
    private Result(int code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }

    // 成功静态方法
    public static <T> Result<T> success(T data) {
        return new Result<>(200, data, "ok");
    }

    // 失败静态方法
    public static <T> Result<T> error(int code, String message) {
        return new Result<>(code, null, message);
    }
}