package cn.fvti.controller;

import cn.fvti.pojo.Subsidy;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class UserController3 {
    @RequestMapping("/checkUser3")
    public String handle(Subsidy subsidy, Model model){
        System.out.println(subsidy+"用来观察是否封装成功");
        model.addAttribute("info",subsidy);
        return "success3.jsp";
    }
}
