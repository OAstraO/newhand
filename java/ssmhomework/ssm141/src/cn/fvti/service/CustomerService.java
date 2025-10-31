package cn.fvti.service;

import cn.fvti.pojo.Customer;
//业务层接口
public interface CustomerService {
    public Customer findCustomerById(Integer id);
}
