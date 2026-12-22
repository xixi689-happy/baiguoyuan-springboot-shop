package com.example.baiguoyuan.controller;

import com.example.baiguoyuan.entity.Address;
import com.example.baiguoyuan.entity.User;
import com.example.baiguoyuan.service.AddressService;
import com.example.baiguoyuan.util.Result;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping("/address")
public class AddressController {

    @Resource
    private AddressService addressService;

    // 获取当前登录用户所有地址
    @GetMapping("/list")
    public Result<?> getAddressList(HttpSession session){
        User user = (User) session.getAttribute("loginUser");
        if(user == null){
            return Result.error("请先登录");
        }
        List<Address> list = addressService.getAddressByUserId(Math.toIntExact(user.getId()));
        return Result.success(list);
    }

    // 新增地址
    @PostMapping("/add")
    public Result<?> addAddress(Address address, HttpSession session){
        User user = (User) session.getAttribute("loginUser");
        if(user == null){
            return Result.error("请先登录");
        }
        address.setUserId(Math.toIntExact(user.getId()));
        int rows = addressService.addAddress(address);
        return rows > 0 ? Result.success("新增地址成功") : Result.error("新增失败");
    }

    // 删除地址
    @DeleteMapping("/delete/{id}")
    public Result<?> delAddress(@PathVariable Integer id){
        int rows = addressService.delAddress(id);
        return rows > 0 ? Result.success("删除成功") : Result.error("删除失败");
    }

    // 修改地址
    @PostMapping("/update")
    public Result<?> updateAddress(Address address, HttpSession session){
        User user = (User) session.getAttribute("loginUser");
        if(user == null){
            return Result.error("请先登录");
        }
        address.setUserId(Math.toIntExact(user.getId()));
        int rows = addressService.updateAddress(address);
        return rows > 0 ? Result.success("修改成功") : Result.error("修改失败");
    }

    // 设置默认地址：路径RESTful /setDefault/{id}
    @PostMapping("/setDefault/{id}")
    public Result<?> setDefault(@PathVariable Integer id, HttpSession session){
        User user = (User) session.getAttribute("loginUser");
        if(user == null){
            return Result.error("请先登录");
        }
        addressService.setDefault(id, Math.toIntExact(user.getId()));
        return Result.success("设为默认地址成功");
    }
}