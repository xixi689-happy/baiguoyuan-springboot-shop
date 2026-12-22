package com.example.baiguoyuan.controller;

import com.example.baiguoyuan.entity.User;
import com.example.baiguoyuan.service.UserService;
import com.example.baiguoyuan.util.Result;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/admin/user")
public class AdminUserController {

    @Resource
    private UserService userService;

    /**
     * 1. 查询所有用户列表
     */
    @GetMapping("/list")
    public Result<?> getUserList() {
        List<User> list = userService.getAllUser();
        return Result.success(list);
    }

    /**
     * 2. 根据ID查询用户详情
     */
    @GetMapping("/detail/{id}")
    public Result<?> getUserDetail(@PathVariable Integer id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success(user);
    }

    /**
     * 3. 新增后台用户
     */
    @PostMapping("/add")
    public Result<?> addUser(User user) {
        // 简单非空校验
        if (user.getUsername() == null || "".equals(user.getUsername())) {
            return Result.error("用户名不能为空");
        }
        if (user.getPassword() == null || "".equals(user.getPassword())) {
            return Result.error("密码不能为空");
        }
        int rows = userService.addUser(user);
        return rows > 0 ? Result.success("新增用户成功") : Result.error("新增失败，用户名已存在");
    }

    /**
     * 4. 编辑用户信息
     */
    @PostMapping("/update")
    public Result<?> updateUser(User user) {
        int rows = userService.editUser(user);
        return rows > 0 ? Result.success("编辑用户成功") : Result.error("编辑失败");
    }

    /**
     * 5. 删除用户
     */
    @DeleteMapping("/delete/{id}")
    public Result<?> deleteUser(@PathVariable Integer id) {
        int rows = userService.delUser(id);
        return rows > 0 ? Result.success("删除用户成功") : Result.error("删除失败");
    }

    /**
     * 6. 修改账号状态：禁用 / 启用
     * status: 1=正常  0=禁用
     */
    @PostMapping("/status/{id}/{status}")
    public Result<?> changeStatus(@PathVariable Integer id, @PathVariable Integer status) {
        int rows = userService.changeStatus(id, status);
        if (rows > 0) {
            String msg = status == 1 ? "账号已启用" : "账号已禁用";
            return Result.success(msg);
        }
        return Result.error("状态修改失败");
    }
}