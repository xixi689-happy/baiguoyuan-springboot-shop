package com.example.baiguoyuan.mapper;

import com.example.baiguoyuan.entity.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
@Mapper
public interface OrderMapper {
    // 根据用户id查询订单
    List<Order> selectOrderByUserId(@Param("userId") Long userId);
    // 新增订单
    int insertOrder(Order order);
}

