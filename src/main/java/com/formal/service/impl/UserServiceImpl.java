package com.formal.service.impl;

import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.formal.common.BusinessException;
import com.formal.common.LoginCheckUtil;
import com.formal.mapper.UserMapper;
import com.formal.model.entity.User;
import com.formal.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    /**
     * 1. 用户注册
     */
    @Override
    public long userRegister(String username, String password) {
        // 1. 使用JSR303 参数校验
        log.info("用户注册，用户名：{}", username);
        // 2. 校验用户名是否重复
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, username);
        long count = this.count(queryWrapper);
        if (count > 0) {
            throw new BusinessException(400, "用户名已存在");
        }

        // 3. 密码加密（绝对不能明文存库）
        String encryptPassword = BCrypt.hashpw(password);

        // 4. 插入数据库
        User user = new User();
        user.setUsername(username);
        user.setPassword(encryptPassword);
        boolean saveResult = this.save(user);
        if (!saveResult) {
            throw new BusinessException(500, "注册失败");
        }

        return user.getId();
    }

    /**
     * 2. 用户登录
     */
    @Override
    public User userLogin(String username, String password, HttpServletRequest request) {
        // 1. 使用JSR303 参数校验
        log.info("用户登录，用户名：{}", username);
        // 2. 查询用户
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, username);
        User user = this.getOne(queryWrapper);
        if (user == null) {
            throw new BusinessException(400, "用户名或密码错误");
        }

        // 3. 校验密码（BCrypt核对）
        if (!BCrypt.checkpw(password, user.getPassword())) {
            throw new BusinessException(400, "用户名或密码错误");
        }

        // 4. 用户脱敏（关键！绝不返回密码给前端）
        User safeUser = new User();
        safeUser.setId(user.getId());
        safeUser.setUsername(user.getUsername());
        safeUser.setAvatarUrl(user.getAvatarUrl());
        safeUser.setProfile(user.getProfile());

        // 5. 存入Session（记录登录态）
        request.getSession().setAttribute("loginUser", safeUser);

        return safeUser;
    }

    /**
     * 3. 获取当前登录用户
     */
    @Override
    public User getLoginUser(HttpServletRequest request) {
        return LoginCheckUtil.getLoginUser(request);
    }
}