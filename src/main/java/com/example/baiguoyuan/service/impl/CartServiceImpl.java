package com.example.baiguoyuan.service.impl;

import com.example.baiguoyuan.entity.Cart;
import com.example.baiguoyuan.entity.Product;
import com.example.baiguoyuan.mapper.CartMapper;
import com.example.baiguoyuan.mapper.ProductMapper;
import com.example.baiguoyuan.service.CartService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    @Resource
    private CartMapper cartMapper;

    @Resource
    private ProductMapper productMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addToCart(Integer userId, Integer productId, Integer quantity) {
        // 1. 校验商品是否存在
        Product product = productMapper.selectById(productId);
        if (product == null) {
            throw new RuntimeException("商品不存在");
        }
        if (product.getStock() < quantity) {
            throw new RuntimeException("商品库存不足");
        }

        // 2. 检查用户购物车中是否已有该商品
        Cart existCart = cartMapper.selectByUserIdAndProductId(userId, productId);
        if (existCart != null) {
            // 已有：数量相加
            existCart.setQuantity(existCart.getQuantity() + quantity);
            return cartMapper.update(existCart) > 0;
        } else {
            // 没有：新增购物车记录
            Cart cart = new Cart();
            cart.setUserId(Long.valueOf(userId));
            cart.setProductId(Long.valueOf(productId));
            cart.setQuantity(quantity);
            return cartMapper.insert(cart) > 0;
        }
    }

    @Override
    public boolean updateQuantity(Integer cartId, Integer quantity) {
        if (quantity <= 0) {
            throw new RuntimeException("数量必须大于0");
        }
        Cart cart = cartMapper.selectById(cartId);
        if (cart == null) {
            throw new RuntimeException("购物车记录不存在");
        }
        cart.setQuantity(quantity);
        return cartMapper.update(cart) > 0;
    }

    @Override
    public boolean deleteCartItem(Integer cartId) {
        return cartMapper.deleteById(cartId) > 0;
    }

    @Override
    public List<Cart> getCartListByUserId(Integer userId) {
        return cartMapper.selectByUserId(userId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean batchDeleteCartItems(List<Integer> cartIds) {
        return cartMapper.batchDelete(cartIds) > 0;
    }
}