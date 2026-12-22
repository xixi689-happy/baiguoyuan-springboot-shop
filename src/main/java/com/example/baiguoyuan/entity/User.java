package com.example.baiguoyuan.entity;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class User {
    private Integer id;
    private String username;
    private String password;
    private String phone;
    private Integer status; // 1-正常  0-禁用
    private Date createTime;
    private String email;
    private String loginIp;      //登录IP
    private LocalDateTime loginTime; //上次登录时间
    private String nickname;
//生成getter、setter方法
}