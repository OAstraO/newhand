package cn.fvti.dao;

import cn.fvti.pojo.Customer;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerDao {
    public Customer findCustomerById(Integer id);
}
