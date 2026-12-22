package com.example.baiguoyuan.mapper;

import com.example.baiguoyuan.entity.OrderItem;
import java.util.List;

public interface OrderItemMapper {
    // 批量新增订单明细
    int batchInsert(List<OrderItem> itemList);
    // 根据订单ID查询明细
    List<OrderItem> selectByOrderId(Integer orderId);

    List<OrderItem> selectItemByOrderId(Long orderId);

    int insertOrderItem(OrderItem orderItem);
}