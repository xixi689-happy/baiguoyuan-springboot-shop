package com.example.baiguoyuan.mapper;

import com.example.baiguoyuan.entity.Orders;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface OrdersMapper {
    // 新增订单
    int insert(Orders orders);
    // 根据用户ID查询订单列表
    List<Orders> selectByUserId(Integer userId);
    // 根据订单ID查询订单
    Orders selectById(Integer id);
    // 修改订单状态
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);
    // 查询平台所有订单（后台）
    List<Orders> selectAllOrder();
}