package com.formal.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户登录请求参数
 */
@Data
public class UserLoginRequest implements Serializable {

    @NotBlank(message = "用户名不能为空")
    @Size(min = 4, max = 20, message = "用户名格式错误")
    private String username;

    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 20, message = "密码格式错误")
    private String password;
}