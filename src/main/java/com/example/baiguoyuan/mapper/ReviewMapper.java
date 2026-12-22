package com.example.baiguoyuan.mapper;

import com.example.baiguoyuan.entity.Review;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
@Mapper
public interface ReviewMapper {
    // 根据订单id查询评价
    List<Review> selectReviewByOrderId(@Param("orderId") Long orderId);
    // 新增评价
    int insertReview(Review review);
}