package com.example.baiguoyuan.service.impl;

import com.example.baiguoyuan.entity.Address;
import com.example.baiguoyuan.mapper.AddressMapper;
import com.example.baiguoyuan.service.AddressService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.annotation.Resource;
import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {

    @Resource
    private AddressMapper addressMapper;

    @Override
    public List<Address> getAddressByUserId(Integer userId) {
        return addressMapper.selectByUserId(userId);
    }

    @Override
    public int addAddress(Address address) {
        // 新增时如果设为默认，先把其他地址取消默认
        if(1 == address.getIsDefault()){
            addressMapper.cancelAllDefault(address.getUserId());
        }
        return addressMapper.insert(address);
    }

    @Override
    public int delAddress(Integer id) {
        return addressMapper.deleteById(id);
    }

    @Override
    public int updateAddress(Address address) {
        if(1 == address.getIsDefault()){
            addressMapper.cancelAllDefault(address.getUserId());
        }
        return addressMapper.update(address);
    }

    @Transactional
    @Override
    public void setDefault(Integer id, Integer userId) {
        // 先全部取消默认
        addressMapper.cancelAllDefault(userId);
        // 再把当前设为默认
        Address addr = new Address();
        addr.setId(id);
        addr.setUserId(userId);
        addr.setIsDefault(1);
        addressMapper.update(addr);
    }

    @Override
    public Address getAddressById(Integer id) {
        return addressMapper.selectById(id);
    }
}