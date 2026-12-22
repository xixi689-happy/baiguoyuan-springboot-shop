package com.example.baiguoyuan.config;

import com.example.baiguoyuan.entity.Admin;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AdminLoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        // 从 Session 获取管理员登录信息
        Admin admin = (Admin) request.getSession().getAttribute("loginAdmin");
        if (admin == null) {
            // 未登录，跳转到后台登录页
            response.sendRedirect("/admin/login.html");
            return false;
        }
        return true;
    }
}