package cn.fvti.springboot41.controller;

import cn.fvti.springboot41.pojo.Student;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;

@Controller
public class StudentController {
    @RequestMapping("/student")
    public String toStudent(HttpServletRequest request){
        Student student=new Student();
        student.setUserid("123456711213");
        student.setName("xxx");
        student.setSex("男");
        request.setAttribute("msg",student);
        return "studentDisplay.html";
    }
}
