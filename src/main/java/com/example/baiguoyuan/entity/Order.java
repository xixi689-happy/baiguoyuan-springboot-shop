package com.example.baiguoyuan.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class Order {
    private Long id;
    private Long userId;
    private BigDecimal totalAmount;
    private Integer status;
    private String address;
    private Date createTime;
}