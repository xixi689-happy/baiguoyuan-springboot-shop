package com.example.baiguoyuan.service;

import com.example.baiguoyuan.entity.OrderItem;
import java.util.List;

public interface OrderItemService {
    List<OrderItem> getItemByOrderId(Long orderId);
    int addOrderItem(OrderItem orderItem);
}