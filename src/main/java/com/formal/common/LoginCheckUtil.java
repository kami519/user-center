package com.formal.common;

import com.formal.model.entity.User;
import jakarta.servlet.http.HttpServletRequest;

/**
 * 登录校验工具类
 */
public class LoginCheckUtil {

    public static User getLoginUser(HttpServletRequest request) {
        Object obj = request.getSession().getAttribute("loginUser");
        User user = (User) obj;
        if (user == null) {
            throw new BusinessException(401, "请先登录");

        }
        return user;
    }
}