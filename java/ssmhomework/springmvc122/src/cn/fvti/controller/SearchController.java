package cn.fvti.controller;

import cn.fvti.pojo.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class SearchController {
    @RequestMapping("/user/{id}")
    @ResponseBody
    public Employee search(@PathVariable String id){
        System.out.println(id);
        Employee employee=new Employee();
        employee.setNumber(id);
        if(id.equals("202312046503341")){
            employee.setUsername("陈弘");
        }
        return employee;//返回java对象
    }
}
