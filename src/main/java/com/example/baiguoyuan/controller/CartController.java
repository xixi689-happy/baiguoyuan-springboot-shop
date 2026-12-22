package com.example.baiguoyuan.controller;

import com.example.baiguoyuan.entity.Cart;
import com.example.baiguoyuan.entity.User;
import com.example.baiguoyuan.service.CartService;
import com.example.baiguoyuan.util.Result;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Resource
    private CartService cartService;

    /**
     * 添加商品到购物车
     * quantity增加defaultValue="1"，前端不传自动默认1件
     */
    @RequestMapping(value = "/add",method = {RequestMethod.GET,RequestMethod.POST})
    public Result<?> addToCart(@RequestParam Integer productId,
                               @RequestParam(defaultValue = "1") Integer quantity,
                               HttpSession session) {
        // 从Session中获取当前登录用户对象
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return Result.error("请先登录");
        }
        Integer userId = loginUser.getId();
        try {
            boolean success = cartService.addToCart(userId, productId, quantity);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 修改购物车商品数量
     */
    @PostMapping("/update")
    public Result<?> updateQuantity(@RequestParam Integer cartId,
                                    @RequestParam Integer quantity) {
        try {
            boolean success = cartService.updateQuantity(cartId, quantity);
            return success ? Result.success("修改成功") : Result.error("修改失败");
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 删除购物车商品
     */
    @DeleteMapping("/delete/{cartId}")
    public Result<?> deleteCartItem(@PathVariable Integer cartId) {
        boolean success = cartService.deleteCartItem(cartId);
        return success ? Result.success("删除成功") : Result.error("删除成功");
    }

    /**
     * 获取当前用户购物车列表
     */
    @GetMapping("/list")
    public Result<List<Cart>> getCartList(HttpSession session) {
        // 从Session中获取当前登录用户对象
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return Result.error("请先登录");
        }
        Integer userId = loginUser.getId();
        List<Cart> list = cartService.getCartListByUserId(userId);
        return Result.success(list);
    }
}