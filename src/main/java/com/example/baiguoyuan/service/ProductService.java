package com.example.baiguoyuan.service;

import com.example.baiguoyuan.entity.Product;
import java.util.List;

public interface ProductService {
    //后台：查询全部商品
    List<Product> findAll();

    //前台：查询所有上架商品
    List<Product> getAllUpProduct();

    //前台：模糊搜索商品
    List<Product> search(String keyword);

    //根据id查询商品详情
    Product findById(Integer id);

    //前台详情接口
    Product getById(Integer id);

    //新增商品
    int addProduct(Product product);

    //修改商品
    int editProduct(Product product);

    //删除商品
    int delProduct(Integer id);
}