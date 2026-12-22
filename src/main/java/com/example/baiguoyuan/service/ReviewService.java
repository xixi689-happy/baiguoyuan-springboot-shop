package com.example.baiguoyuan.service;

import com.example.baiguoyuan.entity.Review;
import java.util.List;

public interface ReviewService {
    List<Review> getReviewByOrderId(Long orderId);
    int addReview(Review review);
}