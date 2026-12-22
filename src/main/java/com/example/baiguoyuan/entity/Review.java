package com.example.baiguoyuan.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Review {
    private Long id;
    private Long orderId;
    private Long userId;
    private Integer rating;
    private String content;
    private Date createTime;
}