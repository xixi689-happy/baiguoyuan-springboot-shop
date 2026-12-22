package com.example.baiguoyuan.mapper;

import com.example.baiguoyuan.entity.Admin;
import org.apache.ibatis.annotations.Param;

public interface AdminMapper {
    // 根据账号密码查询管理员（登录用）
    Admin selectByUsernameAndPwd(@Param("username") String username,
                                 @Param("password") String password);
}