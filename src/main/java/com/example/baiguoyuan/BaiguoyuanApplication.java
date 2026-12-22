package com.example.baiguoyuan;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// 扫描整个mapper包，路径必须和你项目mapper包一致
@MapperScan("com.example.baiguoyuan.mapper")
@SpringBootApplication
public class BaiguoyuanApplication {
    public static void main(String[] args) {
        SpringApplication.run(BaiguoyuanApplication.class, args);
    }
}