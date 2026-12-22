package com.example.baiguoyuan.controller;

import com.example.baiguoyuan.entity.Product;
import com.example.baiguoyuan.service.ProductService;
import com.example.baiguoyuan.util.Result;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/admin/product")
public class AdminProductController {

    @Resource
    private ProductService productService;

    // 查询所有商品
    @GetMapping("/list")
    public Result<?> getProductList() {
        List<Product> list = productService.findAll();
        return Result.success(list);
    }

    // 根据ID查询单个商品
    @GetMapping("/{id}")
    public Result<?> getProductById(@PathVariable Integer id) {
        Product product = productService.findById(id);
        return product != null ? Result.success(product) : Result.error("商品不存在");
    }

    // 新增商品
    @PostMapping("/add")
    public Result<?> addProduct(Product product) {
        int rows = productService.addProduct(product);
        return rows > 0 ? Result.success("新增商品成功") : Result.error("新增失败");
    }

    // 编辑商品
    @PostMapping("/update")
    public Result<?> updateProduct(Product product) {
        int rows = productService.editProduct(product);
        return rows > 0 ? Result.success("编辑商品成功") : Result.error("编辑失败");
    }

    // 删除商品
    @DeleteMapping("/delete/{id}")
    public Result<?> deleteProduct(@PathVariable Integer id) {
        int rows = productService.delProduct(id);
        return rows > 0 ? Result.success("删除成功") : Result.error("删除失败");
    }
}