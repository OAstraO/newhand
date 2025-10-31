package cn.fvti.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
@Controller
public class SecondController {
    @RequestMapping("/second")
    public String handle(Model model){
        model.addAttribute("msg","这是我的第二个springmvc程序");
        return "/second.jsp";
    }
}
