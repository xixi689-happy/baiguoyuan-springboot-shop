package com.example.baiguoyuan.entity;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class Coupon {
    private Long id;
    private String name;
    private BigDecimal discount;
    private BigDecimal minAmount;
}