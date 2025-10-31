package cn.fvti.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

public class UserController6 {
    @RequestMapping("/saveDate")
    public String handle(Model model, String ids[]){
//        ids用来绑定表单中复选框提交过来的数组
        if(ids!=null){
            for(String id:ids) System.out.println(id);
        }
        return "show.jsp";
    }
}
