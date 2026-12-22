package com.example.baiguoyuan.service.impl;

import com.example.baiguoyuan.entity.Product;
import com.example.baiguoyuan.mapper.ProductMapper;
import com.example.baiguoyuan.service.ProductService;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Resource
    private ProductMapper productMapper;

    @Override
    public List<Product> findAll() {
        return productMapper.selectAll();
    }

    @Override
    public List<Product> getAllUpProduct() {
        return productMapper.selectByStatusUp();
    }

    @Override
    public List<Product> search(String keyword) {
        return productMapper.searchProduct(keyword);
    }

    @Override
    public Product findById(Integer id) {
        return productMapper.selectById(id);
    }

    @Override
    public Product getById(Integer id) {
        return productMapper.selectById(id);
    }

    @Override
    public int addProduct(Product product) {
        return productMapper.insert(product);
    }

    @Override
    public int editProduct(Product product) {
        return productMapper.update(product);
    }

    @Override
    public int delProduct(Integer id) {
        return productMapper.deleteById(id);
    }
}