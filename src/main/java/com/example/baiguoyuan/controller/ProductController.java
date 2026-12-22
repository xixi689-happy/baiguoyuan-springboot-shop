package com.example.baiguoyuan.controller;

import com.example.baiguoyuan.entity.Product;
import com.example.baiguoyuan.service.ProductService;
import com.example.baiguoyuan.util.Result;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Resource
    private ProductService productService;

    /**
     * 首页、商品中心：查询所有上架商品
     */
    @GetMapping("/list")
    public Result<List<Product>> listAll() {
        List<Product> list = productService.getAllUpProduct();
        return Result.success(list);
    }

    /**
     * 商品模糊搜索
     * @param keyword 搜索关键词
     */
    @GetMapping("/search")
    public Result<List<Product>> search(@RequestParam String keyword) {
        List<Product> list = productService.search(keyword);
        return Result.success(list);
    }

    /**
     * 商品详情接口 【前端调用：/product/detail?id=9】
     * @param id 商品主键
     */
    @GetMapping("/detail")
    public Result<Product> detail(@RequestParam Integer id) {
        Product product = productService.getById(id);
        return Result.success(product);
    }

    /**
     * 后台管理：查询全量商品（含下架）
     */
    @GetMapping("/admin/list")
    public Result<List<Product>> adminList() {
        return Result.success(productService.findAll());
    }
}