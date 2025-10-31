package cn.fvti.controller;

import cn.fvti.pojo.Customer;
import cn.fvti.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CustomerController {
    @Autowired
// 在业务层的对象自动注入
    private CustomerService customerService;
    @RequestMapping("/findCustomerById")
    public String findCustomerById(Integer id, Model model){
        System.out.println("在控制台输出"+id+"表明控制台绑定数据");
        Customer customer=customerService.findCustomerById(id);
        System.out.println(customer+"这是测试语句，看业务层是否返回到控制器层");
//        return null;
//        接下去要页面就给页面，要json就转json（给vue）
        model.addAttribute("msg",customer);
        return "showCustomer";
    }
}
