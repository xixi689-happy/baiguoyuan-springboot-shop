package com.example.baiguoyuan.service;

import com.example.baiguoyuan.dto.UserRegisterDTO;
import com.example.baiguoyuan.entity.User;
import com.example.baiguoyuan.util.Result;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

public interface UserService {

    // 登录查询
    User getUserByUsername(String username);

    // 查询全部用户
    List<User> getAllUser();

    // 根据ID查询用户
    User getUserById(Integer id);

    // 新增用户
    int addUser(User user);

    // 编辑用户
    int editUser(User user);

    // 删除用户
    int delUser(Integer id);

    // 修改账号状态：禁用/启用
    int changeStatus(Integer id, Integer status);
    // 用户注册
    int register(User user);

    void sendCode(String email);
    Result register(UserRegisterDTO dto);
    Result<?> login(String username, String password);
    //生成验证码（5位大小写+数字，存入Redis，5分钟有效期）
    String createCode(String sessionId);
    //带验证码登录
    Result<?> login(String username, String password, String inputCode, HttpServletRequest request);

    //====新增：个人中心接口====
    //根据id查询用户详情(个人中心回填)
    User getById(Integer id);
    //修改昵称、手机号、邮箱
    void updateUserInfo(Integer id, String nickname, String phone, String email);
    //校验原密码+修改新密码
    Result<String> updatePassword(Integer userId, String oldPwd, String newPwd);
}