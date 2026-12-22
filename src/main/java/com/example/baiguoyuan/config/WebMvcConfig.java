package com.example.baiguoyuan.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 1. 前台用户拦截器：只拦截 cart order address 接口
        registry.addInterceptor(new UserLoginInterceptor())
                .addPathPatterns("/cart/**", "/order/**", "/address/**")
                .excludePathPatterns(
                        // 放行登录注册页面+接口
                        "/login.html",
                        "/register.html",
                        "/user/login",
                        "/user/register",
                        "/user/logout",
                        // 放行前端静态页面【关键：解决点个人中心自动跳登录】
                        "/index.html",
                        "/productList.html",
                        "/person.html",
                        "/order.html",
                        "/cart.html",
                        "/address.html"
                );

        // 2. 管理员拦截器：拦截所有 /admin 下接口与页面
        registry.addInterceptor(new AdminLoginInterceptor())
                .addPathPatterns("/admin/**")
                .excludePathPatterns(
                        "/admin/login.html",  // 登录页面
                        "/admin/login",       // 登录接口
                        "/admin/logout",      // 退出接口（可选）
                        "/admin/product/list" // 放行商品列表接口
                );
    }
}