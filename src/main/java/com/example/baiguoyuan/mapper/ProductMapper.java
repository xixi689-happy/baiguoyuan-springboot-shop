package com.example.baiguoyuan.mapper;

import com.example.baiguoyuan.entity.Product;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface ProductMapper {
    // 查询所有商品（后台管理全部）
    List<Product> selectAll();

    // 查询上架商品（前台首页）
    List<Product> selectByStatusUp();

    // 商品模糊搜索：商品名称/分类模糊查询
    List<Product> searchProduct(@Param("key") String key);

    // 根据ID查询单个商品
    Product selectById(Integer id);

    // 新增商品
    int insert(Product product);

    // 修改商品
    int update(Product product);

    // 删除商品
    int deleteById(Integer id);

    // 扣减库存（前台下单用）
    int reduceStock(@Param("id") Integer id, @Param("num") Integer num);
}