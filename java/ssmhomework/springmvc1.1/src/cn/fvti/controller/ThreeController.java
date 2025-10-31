package cn.fvti.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
@Controller
public class ThreeController {
    @RequestMapping("/third")//设置访问页面的路径
    public String handle(Model model){
        model.addAttribute("msg","用model保存数据，像页面传输");
        return "three";
    }
}
