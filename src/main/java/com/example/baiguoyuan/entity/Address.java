package com.example.baiguoyuan.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Address {
    private Integer id;
    private Integer userId;
    private String receiverName;
    private String phone;
    private String addressDetail;
    private Integer isDefault = 0;
    private Date createTime;
}