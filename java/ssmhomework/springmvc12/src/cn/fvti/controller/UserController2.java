package cn.fvti.controller;

import cn.fvti.pojo.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
@Controller
public class UserController2 {
    @RequestMapping("/checkUser2")
    public String handle(Model model, User user){
            System.out.println(user+"有绑定到服务器就在这输出");
            if("202312046503303".equals(user.getUserid())&"郑晓婷".equals(user.getUsername())){
                model.addAttribute("msg",user);
                return"success2.jsp";
            }else{
                model.addAttribute("msg2","遗憾，无此学号或姓名");
                return "login2.jsp";
            }

    }
}
