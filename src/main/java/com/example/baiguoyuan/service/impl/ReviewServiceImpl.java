package com.example.baiguoyuan.service.impl;

import com.example.baiguoyuan.entity.Review;
import com.example.baiguoyuan.mapper.ReviewMapper;
import com.example.baiguoyuan.service.ReviewService;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    // 注解必须写在成员变量上方
    @Resource
    private ReviewMapper reviewMapper;

    @Override
    public List<Review> getReviewByOrderId(Long orderId) {
        return reviewMapper.selectReviewByOrderId(orderId);
    }

    @Override
    public int addReview(Review review) {
        return reviewMapper.insertReview(review);
    }
}