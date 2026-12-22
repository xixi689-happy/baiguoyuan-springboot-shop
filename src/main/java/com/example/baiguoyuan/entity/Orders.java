package com.example.baiguoyuan.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
public class Orders {
    private Integer id;
    private String orderNo;
    private Integer userId;
    private Integer addressId;
    private BigDecimal totalPrice;
    private Integer status;
    private Date createTime;
    private Date payTime;
    private Date sendTime;
    private Date finishTime;


    @JsonIgnore
    private Address address;

    @JsonIgnore
    private List<OrderItem> itemList;
}