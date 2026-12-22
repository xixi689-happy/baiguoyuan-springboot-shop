package com.example.baiguoyuan.util;

import lombok.Data;

@Data
public class Result<T> {
    // 状态码：200成功，500通用失败、5001验证码错、5002账号已注册
    private Integer code;
    // 提示信息
    private String msg;
    // 返回数据
    private T data;

    /**
     * 成功返回（携带数据）
     */
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("操作成功");
        result.setData(data);
        return result;
    }

    /**
     * 成功返回（无返回数据，发送验证码/注册成功用）
     */
    public static <T> Result<T> success() {
        return success(null);
    }

    /**
     * 通用失败：默认code=500，只传提示文字（如邮箱格式错误）
     */
    public static <T> Result<T> error(String msg) {
        Result<T> result = new Result<>();
        result.setCode(500);
        result.setMsg(msg);
        return result;
    }

    /**
     * 自定义错误码+提示（专门用于5001验证码错误、5002账号已存在）
     */
    public static <T> Result<T> error(Integer code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }
}