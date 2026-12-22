package com.example.baiguoyuan.controller;

import com.example.baiguoyuan.entity.User;
import com.example.baiguoyuan.service.UserService;
import com.example.baiguoyuan.util.Result;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;
    @Resource
    private RedisTemplate<String,String> redisTemplate;

    /**
     * 获取验证码字符串存入Redis
     */
    @GetMapping("/getCode")
    public String getCode(HttpServletRequest request){
        String sessionId = request.getSession().getId();
        //调用service生成5位验证码
        String code = userService.createCode(sessionId);
        return code;
    }

    /**
     * 登录：账号+密码+验证码
     */
    @PostMapping("/login")
    public Result<?> login(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String inputCode,
                           HttpServletRequest request) {
        return userService.login(username, password, inputCode, request);
    }

    /**
     * 退出登录
     */
    @PostMapping("/logout")
    public Result<?> logout(HttpSession session) {
        session.invalidate();
        return Result.success("退出成功");
    }

    //====================个人中心新增接口开始====================
    /**
     * 获取当前登录用户信息（前端person.html加载使用）
     */
    @GetMapping("/getLoginUser")
    public Result<User> getLoginUser(HttpSession session){
        User loginUser = (User) session.getAttribute("loginUser");
        if(loginUser == null){
            return Result.error("未登录");
        }
        return Result.success(loginUser);
    }

    /**
     * 根据用户ID查询完整信息（回填表单）
     */
    @GetMapping("/getInfo/{id}")
    public Result<User> getInfo(@PathVariable Integer id){
        User user = userService.getById(id);
        return Result.success(user);
    }

    /**
     * 修改个人资料：昵称、手机、邮箱
     */
    @PostMapping("/updateInfo")
    public Result<String> updateInfo(@RequestParam Integer id,
                                     @RequestParam String nickname,
                                     @RequestParam String phone,
                                     @RequestParam String email){
        userService.updateUserInfo(id,nickname,phone,email);
        return Result.success("资料修改成功");
    }

    /**
     * 修改登录密码：校验原密码，设置新密码
     */
    @PostMapping("/updatePwd")
    public Result<String> updatePwd(@RequestParam Integer userId,
                                    @RequestParam String oldPwd,
                                    @RequestParam String newPwd,
                                    HttpSession session){
        Result<String> res = userService.updatePassword(userId,oldPwd,newPwd);
        //修改成功销毁session，前端跳转登录
        if(res.getCode() == 200){
            session.invalidate();
        }
        return res;
    }
    //====================个人中心新增接口结束====================
}