package com.formal.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.formal.model.entity.User;
import jakarta.servlet.http.HttpServletRequest;

public interface UserService extends IService<User> {
    // 这里先空着，下节课我们写注册和登录的具体方法

    /**
     * 用户注册
     * @param username 用户名
     * @param password 密码
     * @return 用户ID
     */
    long userRegister(String username,String password);

    /**
     * 用户登录
     * @param username 用户名
     * @param password 密码
     * @param request 请求对象
     * @return 用户对象
     */
    User userLogin(String username, String password, HttpServletRequest request);

    /**
     * 获取当前用户信息
     * @param request 请求对象
     * @return 当前用户对象
     */
    User getLoginUser(HttpServletRequest request);
}