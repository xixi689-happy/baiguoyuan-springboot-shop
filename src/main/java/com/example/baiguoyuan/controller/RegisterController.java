package com.example.baiguoyuan.controller;

import com.example.baiguoyuan.dto.UserRegisterDTO;
import com.example.baiguoyuan.service.UserService;
import com.example.baiguoyuan.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RegisterController {
    @Autowired
    private UserService userService;

    @GetMapping("/sendEmailCode")
    public Result sendCode(String email){
        String reg="^\\w+([-+.]\\w+)*@\\w+([-.]\\w+)*\\.\\w+([-.]\\w+)*$";
        if(!email.matches(reg)){
            return Result.error(500,"邮箱格式错误");
        }
        userService.sendCode(email);
        return Result.success();
    }

    @PostMapping("/register")
    public Result register(@RequestBody UserRegisterDTO dto){
        return userService.register(dto);
    }
}