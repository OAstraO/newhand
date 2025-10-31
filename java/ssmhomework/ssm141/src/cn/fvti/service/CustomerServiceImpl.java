package cn.fvti.service;
import cn.fvti.dao.CustomerDao;
import cn.fvti.pojo.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
//业务层实现接口

public class CustomerServiceImpl implements CustomerService{
    @Autowired//将dao层的对象自动注入到下面属性
    private CustomerDao customerDao;
    @Override
    public Customer findCustomerById(Integer id){
        System.out.println(id+"在业务层输出表单提交的编号");
        Customer customer=customerDao.findCustomerById(id);
        System.out.println(customer+"调用dao层的查询映射器，看看有没有查询到内容");
        return customer;
    }

}
