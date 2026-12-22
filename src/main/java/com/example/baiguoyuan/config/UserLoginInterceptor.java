package com.example.baiguoyuan.config;

import com.example.baiguoyuan.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

public class UserLoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user == null) {
            //区分页面跳转 和 ajax接口请求
            String ajax = request.getHeader("X-Requested-With");
            if ("XMLHttpRequest".equals(ajax)) {
                //前端fetch接口 → 返回json弹窗提示
                response.setContentType("application/json;charset=utf-8");
                response.getWriter().write("{\"code\":401,\"msg\":\"请先登录\"}");
            } else {
                //直接打开cart.html页面 → 跳转到登录页
                response.sendRedirect("/login.html");
            }
            return false;
        }
        return true;
    }
}