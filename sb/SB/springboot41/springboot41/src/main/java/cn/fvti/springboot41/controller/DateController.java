package cn.fvti.springboot41.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Date;

@Controller
public class DateController {
    @RequestMapping("/date")
    public String toDate(Model model){
        Date date=new Date();
        model.addAttribute("now",date);
        return "dateDisplay.html";
    }
}
