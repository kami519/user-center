package com.formal.common;

import lombok.Getter;

/**
 * 自定义业务异常
 * 讲解：专门用来抛出我们业务逻辑里的错误（比如“用户名已存在”）
 */
@Getter
public class BusinessException extends RuntimeException {
    private final int code;

    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }
}