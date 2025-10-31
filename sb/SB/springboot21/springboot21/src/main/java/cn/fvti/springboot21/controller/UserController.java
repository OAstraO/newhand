package cn.fvti.springboot21.controller;

import cn.fvti.springboot21.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private User user;
    @RequestMapping("/user")
    public String user(){
        return user.toString();
    }
}
