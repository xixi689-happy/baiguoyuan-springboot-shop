package com.example.baiguoyuan.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class Fruit {
    private Integer id;
    private String fruitName;  // 百香果名称
    private String address;    // 产地
    private BigDecimal price;  // 单价（改用BigDecimal，金额标准类型）
    private Integer stock;     // 库存
    private String img;        // 图片地址
    private String intro;      // 简介
    private Integer categoryId;// 分类ID
    private Date createTime;   // 创建时间
}