package com.example.baiguoyuan.controller;

import com.example.baiguoyuan.entity.Orders;
import com.example.baiguoyuan.service.OrderService;
import com.example.baiguoyuan.util.Result;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/admin/order")
public class AdminOrderController {

    @Resource
    private OrderService orderService;

    // 查询平台所有订单
    @GetMapping("/list")
    public Result<?> getAllOrder() {
        List<Orders> list = orderService.getAllOrder();
        return Result.success(list);
    }

    // 订单详情
    @GetMapping("/detail/{id}")
    public Result<?> getDetail(@PathVariable Integer id) {
        Orders order = orderService.getOrderDetail(id);
        return order != null ? Result.success(order) : Result.error("订单不存在");
    }

    // 订单发货
    @PostMapping("/send/{id}")
    public Result<?> sendOrder(@PathVariable Integer id) {
        boolean res = orderService.sendOrder(id);
        return res ? Result.success("发货成功") : Result.error("发货失败，仅待发货订单可操作");
    }

    // 标记订单完成
    @PostMapping("/finish/{id}")
    public Result<?> finishOrder(@PathVariable Integer id) {
        boolean res = orderService.finishOrder(id);
        return res ? Result.success("订单已标记完成") : Result.error("操作失败，仅已发货订单可完成");
    }
}