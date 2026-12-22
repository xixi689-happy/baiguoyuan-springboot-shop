package com.example.baiguoyuan.service.impl;

import com.example.baiguoyuan.entity.Coupon;
import com.example.baiguoyuan.mapper.CouponMapper;
import com.example.baiguoyuan.service.CouponService;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import java.util.List;

@Service
public class CouponServiceImpl implements CouponService {

    @Resource
    private CouponMapper couponMapper;

    @Override
    public List<Coupon> getAllCoupon() {
        return couponMapper.selectAllCoupon();
    }
}