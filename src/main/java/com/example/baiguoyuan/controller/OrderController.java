package com.example.baiguoyuan.controller;

import com.example.baiguoyuan.entity.Orders;
import com.example.baiguoyuan.entity.User;
import com.example.baiguoyuan.service.OrderService;
import com.example.baiguoyuan.util.Result;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Resource
    private OrderService orderService;

    /**
     * 创建订单（结算购物车）
     * @param addressId 收货地址ID
     */
    @PostMapping("/create")
    public Result<?> createOrder(@RequestParam Integer addressId, HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return Result.error("请先登录");
        }
        try {
            String orderNo = orderService.createOrder(Math.toIntExact(user.getId()), addressId);
            return Result.success("下单成功，订单编号：" + orderNo);
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 查询我的所有订单
     */
    @GetMapping("/list")
    public Result<?> getOrderList(HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return Result.error("请先登录");
        }
        List<Orders> list = orderService.getUserOrderList(Math.toIntExact(user.getId()));
        return Result.success(list);
    }

    /**
     * 取消订单
     */
    @PostMapping("/cancel/{orderId}")
    public Result<?> cancelOrder(@PathVariable Integer orderId, HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return Result.error("请先登录");
        }
        boolean res = orderService.cancelOrder(orderId, Math.toIntExact(user.getId()));
        return res ? Result.success("订单已取消") : Result.error("取消失败，仅待付款订单可取消");
    }

    /**
     * 订单详情
     */
    @GetMapping("/detail/{orderId}")
    public Result<?> getOrderDetail(@PathVariable Integer orderId, HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return Result.error("请先登录");
        }
        Orders order = orderService.getOrderDetail(orderId);
        if (order == null || !order.getUserId().equals(user.getId())) {
            return Result.error("订单不存在");
        }
        return Result.success(order);
    }
}