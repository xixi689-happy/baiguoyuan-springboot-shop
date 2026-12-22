package com.example.baiguoyuan.service;

import com.example.baiguoyuan.entity.Cart;
import java.util.List;

public interface CartService {

    /**
     * 添加商品到购物车
     * @param userId 用户ID
     * @param productId 商品ID
     * @param quantity 数量
     * @return 是否成功
     */
    boolean addToCart(Integer userId, Integer productId, Integer quantity);

    /**
     * 修改购物车中商品数量
     * @param cartId 购物车ID
     * @param quantity 新数量
     * @return 是否成功
     */
    boolean updateQuantity(Integer cartId, Integer quantity);

    /**
     * 删除购物车中的商品
     * @param cartId 购物车ID
     * @return 是否成功
     */
    boolean deleteCartItem(Integer cartId);

    /**
     * 获取用户的购物车列表
     * @param userId 用户ID
     * @return 购物车列表
     */
    List<Cart> getCartListByUserId(Integer userId);

    /**
     * 批量删除购物车商品（下单后清空）
     * @param cartIds 购物车ID数组
     * @return 是否成功
     */
    boolean batchDeleteCartItems(List<Integer> cartIds);
}