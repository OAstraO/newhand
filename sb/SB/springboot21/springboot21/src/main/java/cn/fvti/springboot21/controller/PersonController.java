package cn.fvti.springboot21.controller;

import cn.fvti.springboot21.pojo.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PersonController {
    @Autowired
    private Person person;
    //自动注入person对象
    @RequestMapping("/person")
   public String person(){
       return person.toString();
   }

}
