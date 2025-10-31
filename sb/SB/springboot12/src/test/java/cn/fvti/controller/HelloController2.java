package cn.fvti.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//标记为控制器，并直接返回jason数据 字符串而非视图
public class HelloController2 {
    @RequestMapping ("/hello2")
    //请求到 /hello2 路径
    public String hello2(){
        return "我爱你，云计算3班";
    }
}
