package cn.fvti.springboot22.controller;
import cn.fvti.springboot22.pojo.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class StudentController {
    @Autowired
    private Student student;
    @RequestMapping("/student")
    public String student(){
        return student.toString();
    }
}
