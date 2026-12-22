package com.example.baiguoyuan.controller;

import com.example.baiguoyuan.entity.Admin;
import com.example.baiguoyuan.mapper.AdminMapper;
import com.example.baiguoyuan.util.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Resource
    private AdminMapper adminMapper;

    /**
     * 管理员登录接口
     * 前端请求路径：/admin/login，请求方式：POST
     */
    @PostMapping("/login")
    public Result<?> login(@RequestParam String username,
                           @RequestParam String password,
                           HttpSession session) {

        // 1. 非空校验
        if (username == null || username.trim().equals("")) {
            return Result.error("账号不能为空");
        }
        if (password == null || password.trim().equals("")) {
            return Result.error("密码不能为空");
        }

        // 2. 根据账号密码查询管理员
        Admin admin = adminMapper.selectByUsernameAndPwd(username, password);

        // 3. 校验账号密码
        if (admin == null) {
            return Result.error("管理员账号或密码错误");
        }

        // 4. 登录成功，存入 Session
        session.setAttribute("loginAdmin", admin);

        // 5. 返回成功
        return Result.success("管理员登录成功");
    }

    /**
     * 管理员退出登录（可选）
     */
    @PostMapping("/logout")
    public Result<?> logout(HttpSession session) {
        session.removeAttribute("loginAdmin");
        return Result.success("已退出管理员登录");
    }
}