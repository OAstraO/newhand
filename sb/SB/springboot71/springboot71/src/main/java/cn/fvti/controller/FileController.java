package cn.fvti.controller;

import cn.fvti.config.CreateUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class FileController {
    @Autowired
    private CreateUser createUser;
    @ResponseBody
    @RequestMapping("/registerdb")
    public  String createUsers(String uname,String pwd1,String pwd2){
        BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
        UserDetails user= User.builder()
                .username(uname)
                .password(encoder.encode(pwd1))
                .roles("commom")
                .build();
        return  createUser.insertUserTodb(user);
    }
    @RequestMapping("/detail/{type}/{path}")
    public String toDetail(@PathVariable("type")String type, @PathVariable("path")String path, Model model){
        model.addAttribute("user",getUser());
        return "detail/"+type+"/"+path;
    }

    public String getUser() {//取得用户名的方法
        SecurityContext securityContext= SecurityContextHolder.getContext();
        Authentication authentication=securityContext.getAuthentication();
        UserDetails userDetails=(UserDetails) authentication.getPrincipal();
        return userDetails.getUsername();//从用户对象中取得用户名
    }

    @RequestMapping("/register")
    public String toRegister(){
        return "/login/register";
    }
    @RequestMapping("/userLogin")
    public String toLoginPage(){
        return "/login/login";
    }
}
