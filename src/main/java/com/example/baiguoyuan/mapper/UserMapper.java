package com.example.baiguoyuan.mapper;

import com.example.baiguoyuan.entity.User;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface UserMapper {

    // 根据用户名查询（登录使用）
    User selectByUsername(String username);

    // 查询所有用户（后台列表）
    List<User> selectAll();

    // 根据ID查询单个用户
    User selectById(Integer id);

    // 新增用户
    int insert(User user);

    // 编辑用户信息(后台完整修改用户)
    int update(User user);

    // 根据ID删除用户
    int deleteById(Integer id);

    // 修改用户状态（禁用/启用）
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);

    // 校验用户名是否存在
    int countByUsername(String username);

    User selectByName(String username);

    //=====【新增：个人中心修改昵称、手机、邮箱（局部更新，不改动密码等字段）】=====
    int updateInfo(@Param("id")Integer id,
                   @Param("nickname")String nickname,
                   @Param("phone")String phone,
                   @Param("email")String email);

    //=====【新增：单独修改用户密码】=====
    int updatePwd(@Param("id")Integer id, @Param("newPwd")String newPwd);
}