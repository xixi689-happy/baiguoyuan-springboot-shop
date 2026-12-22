package com.example.baiguoyuan.service;

import com.example.baiguoyuan.entity.Address;
import java.util.List;

public interface AddressService {
    List<Address> getAddressByUserId(Integer userId);
    int addAddress(Address address);
    int delAddress(Integer id);
    int updateAddress(Address address);
    // 设置默认地址
    void setDefault(Integer id, Integer userId);
    Address getAddressById(Integer id);
}