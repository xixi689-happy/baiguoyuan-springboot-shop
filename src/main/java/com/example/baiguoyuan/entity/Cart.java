package com.example.baiguoyuan.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Cart {
    private Long id;
    private Long userId;
    //cart表product_id就是商品ID，前端固定取这个
    private Long productId;
    private Integer quantity;
    private Date createTime;

    //商品详情字段（连表查询）
    private String productName;
    private Double price;
    private String img;
}