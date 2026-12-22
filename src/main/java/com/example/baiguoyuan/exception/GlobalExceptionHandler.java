package com.example.baiguoyuan.exception;

import com.example.baiguoyuan.util.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Result<?> handleAllException(Exception e) {
        e.printStackTrace();
        return Result.error("系统繁忙，请稍后重试：" + e.getMessage());
    }
}