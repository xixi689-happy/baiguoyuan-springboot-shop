package com.example.baiguoyuan.mapper;

import com.example.baiguoyuan.entity.Address;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface AddressMapper {

    // 根据用户ID查询所有地址
    List<Address> selectByUserId(Integer userId);

    // 新增地址
    int insert(Address address);

    // 根据ID删除地址
    int deleteById(Integer id);

    // 修改地址
    int update(Address address);

    // 把该用户所有地址改为非默认
    int cancelAllDefault(@Param("uid") Integer userId);

    // 根据ID查询单个地址
    Address selectById(Integer id);
}