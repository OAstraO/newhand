package com.itheima.chapter01maven.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @RequestMapping("/first")
    public String index() {
        return "Welcome to Spring Boot Application!";
    }
}
