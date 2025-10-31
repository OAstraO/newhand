package cn.fvti.controller;

import cn.fvti.pojo.Student;
import cn.fvti.pojo.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class UserController {
//    接受json数据，要指明
    @RequestMapping("/testJson")
//        将要返回的java数据转换成json数据
    @ResponseBody
//    json转换成java数据
    public User testJson(@RequestBody User user){
//        加入一个指定的电话号码
        user.setPhone("12345678900");
        System.out.println(user);
//        返回也要指明
        return user;//返回java数据

    }
    @RequestMapping("/transName")
    @ResponseBody
    public Student transName(@RequestBody Student student){
        if("202312046503301".equals(student.getUserid()))student.setUsername("林珑");
        if("202312046503302".equals(student.getUserid()))student.setUsername("杨君翰");
        if("202312046503303".equals(student.getUserid()))student.setUsername("郑晓婷");
        System.out.println(student);
        return student;

    }

}
