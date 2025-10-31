package cn.fvti.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Date;

@Controller
public class DateController {
    @RequestMapping("/saveDate")
    public String handle(Date birthday, Model model){
        System.out.println(birthday);
        model.addAttribute("date",birthday);
        return "showBirthday.jsp";

    }
}
