package com.formal.controller;

import com.formal.common.Result;
import com.formal.model.entity.User;
import com.formal.model.request.UserLoginRequest;
import com.formal.model.request.UserRegisterRequest;
import com.formal.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

        /**
     * 1. 用户注册接口
     */
    @PostMapping("/register")
    public Result<Long> userRegister(@RequestBody @Valid UserRegisterRequest request) {
        long userId = userService.userRegister(request.getUsername(), request.getPassword());
        return Result.success(userId);
    }

    /**
     * 2. 用户登录接口
     */
    @PostMapping("/login")
    public Result<User> userLogin(@RequestBody @Valid UserLoginRequest request, HttpServletRequest servletRequest) {
        User safeUser = userService.userLogin(request.getUsername(), request.getPassword(), servletRequest);
        return Result.success(safeUser);
    }

    /**
     * 3. 获取当前登录用户信息
     */
    @PostMapping("/current")
    public Result<User> currentUser(HttpServletRequest request) {
        User loginUser = userService.getLoginUser(request);
        return Result.success(loginUser);
    }

    /**
     * 用户登出
     */
    @PostMapping("/logout")
    public Result<Boolean> userLogout(HttpServletRequest request) {
        // 移除session里的登录用户
        request.getSession().removeAttribute("loginUser");
        return Result.success(true);
    }
}