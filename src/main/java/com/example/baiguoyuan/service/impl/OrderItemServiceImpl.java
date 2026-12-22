package com.example.baiguoyuan.service.impl;

import com.example.baiguoyuan.entity.OrderItem;
import com.example.baiguoyuan.mapper.OrderItemMapper;
import com.example.baiguoyuan.service.OrderItemService;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import java.util.List;

@Service
public class OrderItemServiceImpl implements OrderItemService {

    @Resource
    private OrderItemMapper orderItemMapper;

    @Override
    public List<OrderItem> getItemByOrderId(Long orderId) {
        return orderItemMapper.selectItemByOrderId(orderId);
    }

    @Override
    public int addOrderItem(OrderItem orderItem) {
        return orderItemMapper.insertOrderItem(orderItem);
    }
}