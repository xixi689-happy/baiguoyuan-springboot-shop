package com.example.baiguoyuan.entity;

import lombok.Data;

@Data
public class Product {
    private Long id;
    private String productName;
    private String categoryName;
    private Double price;
    private Double marketPrice; //数据库 market_price
    private String address;
    private Integer stock;
    private String coverImg;   //数据库 cover_img（图片字段，之前xml错写img已修正）
    private String spec;
    private String detailContent;//数据库 detail_content
    private Integer status;
    // 补充：若后续需要分类ID，对应数据库 category_id
    private Integer categoryId;
}