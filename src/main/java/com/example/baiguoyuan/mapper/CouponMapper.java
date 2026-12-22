package com.example.baiguoyuan.mapper;

import com.example.baiguoyuan.entity.Coupon;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
@Mapper
public interface CouponMapper {
    // 查询所有优惠券
    List<Coupon> selectAllCoupon();
}