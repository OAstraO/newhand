package cn.fvti.springboot31.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CheckController {
    @RequestMapping("/one")
    public String toOne(){
        return "one.html";
    }
}
