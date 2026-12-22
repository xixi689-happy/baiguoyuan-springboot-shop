package com.example.baiguoyuan.service;

import com.example.baiguoyuan.entity.Orders;
import java.util.List;

public interface OrderService {
    // 创建订单（从购物车结算）
    String createOrder(Integer userId, Integer addressId);
    // 查询当前用户所有订单
    List<Orders> getUserOrderList(Integer userId);
    // 取消订单
    boolean cancelOrder(Integer orderId, Integer userId);
    // 根据ID查询订单详情
    Orders getOrderDetail(Integer orderId);
    // 后台：查询全部订单
    List<Orders> getAllOrder();
    // 管理员发货
    boolean sendOrder(Integer orderId);
    // 管理员标记订单完成
    boolean finishOrder(Integer orderId);
}