package com.example.baiguoyuan.service.impl;

import com.example.baiguoyuan.entity.*;
import com.example.baiguoyuan.mapper.*;
import com.example.baiguoyuan.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

@Service
public class OrderServiceImpl implements OrderService {

    @Resource
    private OrdersMapper ordersMapper;
    @Resource
    private OrderItemMapper orderItemMapper;
    @Resource
    private CartMapper cartMapper;
    @Resource
    private ProductMapper productMapper;
    @Resource
    private AddressMapper addressMapper;

    // 订单状态常量【基本int类型，使用==做等值判断】
    private static final int STATUS_WAIT_PAY = 1;    // 待付款（前端取消按钮只显示这个状态）
    private static final int STATUS_WAIT_SEND = 2;   // 待发货
    private static final int STATUS_SENDED = 3;      // 已发货
    private static final int STATUS_FINISH = 4;      // 已完成
    private static final int STATUS_CANCEL = 5;      // 已取消

    @Transactional(rollbackFor = Exception.class)
    @Override
    public String createOrder(Integer userId, Integer addressId) {
        List<Cart> cartList = cartMapper.selectByUserId(userId);
        if (cartList.isEmpty()) {
            throw new RuntimeException("购物车暂无商品，无法下单");
        }

        Address address = addressMapper.selectById(addressId);
        if (address == null || !address.getUserId().equals(userId)) {
            throw new RuntimeException("收货地址不存在");
        }

        String orderNo = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date())
                + userId + String.format("%03d", new Random().nextInt(1000));

        List<OrderItem> itemList = new ArrayList<>();
        BigDecimal totalPrice = BigDecimal.ZERO;

        for (Cart cart : cartList) {
            Product product = productMapper.selectById(Math.toIntExact(cart.getProductId()));
            if(product == null){
                throw new RuntimeException("商品不存在");
            }
            Integer buyNum = cart.getQuantity() == null ? 1 : cart.getQuantity();
            if (product.getStock() < buyNum) {
                throw new RuntimeException("商品【" + product.getProductName() + "】库存不足");
            }
            product.setStock(product.getStock() - buyNum);
            productMapper.update(product);

            OrderItem item = new OrderItem();
            item.setProductId(Math.toIntExact(product.getId()));
            item.setProductName(product.getProductName());
            BigDecimal price = BigDecimal.valueOf(product.getPrice());
            item.setProductPrice(price);
            item.setNum(buyNum);
            BigDecimal subTotal = price.multiply(new BigDecimal(buyNum));
            item.setSubTotal(subTotal);

            totalPrice = totalPrice.add(subTotal);
            itemList.add(item);
        }

        Orders orders = new Orders();
        orders.setOrderNo(orderNo);
        orders.setUserId(userId);
        orders.setAddressId(addressId);
        orders.setTotalPrice(totalPrice);
        orders.setStatus(STATUS_WAIT_PAY);
        ordersMapper.insert(orders);

        for (OrderItem item : itemList) {
            item.setOrderId(orders.getId());
        }
        orderItemMapper.batchInsert(itemList);

        cartMapper.deleteByUserId(userId);
        return orderNo;
    }

    @Override
    public List<Orders> getUserOrderList(Integer userId) {
        List<Orders> orderList = ordersMapper.selectByUserId(userId);
        for (Orders order : orderList) {
            List<OrderItem> itemList = orderItemMapper.selectByOrderId(order.getId());
            if(itemList == null){
                itemList = new ArrayList<>();
            }
            order.setItemList(itemList);

            Address address = addressMapper.selectById(order.getAddressId());
            if(address == null){
                address = new Address();
            }
            order.setAddress(address);
        }
        return orderList;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public boolean cancelOrder(Integer orderId, Integer userId) {
        Orders order = ordersMapper.selectById(orderId);
        // int常量改用 == 判断，消除equals编译报错
        if (order == null || !order.getUserId().equals(userId) || STATUS_WAIT_PAY != order.getStatus()) {
            return false;
        }
        ordersMapper.updateStatus(orderId, STATUS_CANCEL);

        List<OrderItem> itemList = orderItemMapper.selectByOrderId(orderId);
        for (OrderItem item : itemList) {
            Product product = productMapper.selectById(item.getProductId());
            product.setStock(product.getStock() + item.getNum());
            productMapper.update(product);
        }
        return true;
    }

    @Override
    public Orders getOrderDetail(Integer orderId) {
        Orders order = ordersMapper.selectById(orderId);
        if (order != null) {
            List<OrderItem> itemList = orderItemMapper.selectByOrderId(order.getId());
            if(itemList == null) itemList = new ArrayList<>();
            order.setItemList(itemList);

            Address address = addressMapper.selectById(order.getAddressId());
            if(address == null) address = new Address();
            order.setAddress(address);
        }
        return order;
    }

    @Override
    public List<Orders> getAllOrder() {
        List<Orders> allOrders = ordersMapper.selectAllOrder();
        for (Orders order : allOrders) {
            List<OrderItem> itemList = orderItemMapper.selectByOrderId(order.getId());
            if(itemList == null) itemList = new ArrayList<>();
            order.setItemList(itemList);

            Address address = addressMapper.selectById(order.getAddressId());
            if(address == null) address = new Address();
            order.setAddress(address);
        }
        return allOrders;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public boolean sendOrder(Integer orderId) {
        Orders order = ordersMapper.selectById(orderId);
        if (order == null || STATUS_WAIT_SEND != order.getStatus()) {
            return false;
        }
        ordersMapper.updateStatus(orderId, STATUS_SENDED);
        return true;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public boolean finishOrder(Integer orderId) {
        Orders order = ordersMapper.selectById(orderId);
        if (order == null || STATUS_SENDED != order.getStatus()) {
            return false;
        }
        ordersMapper.updateStatus(orderId, STATUS_FINISH);
        return true;
    }
}