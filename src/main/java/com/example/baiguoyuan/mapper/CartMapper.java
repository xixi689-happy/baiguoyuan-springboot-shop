package com.example.baiguoyuan.mapper;

import com.example.baiguoyuan.entity.Cart;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
@Mapper
public interface CartMapper {
    int insert(Cart cart);
    int update(Cart cart);
    int deleteById(Integer id);
    Cart selectById(Integer id);
    List<Cart> selectByUserId(Integer userId);
    Cart selectByUserIdAndProductId(@Param("userId") Integer userId,
                                    @Param("productId") Integer productId);
    int batchDelete(@Param("ids") List<Integer> ids);

    void deleteByUserId(Integer userId);
}