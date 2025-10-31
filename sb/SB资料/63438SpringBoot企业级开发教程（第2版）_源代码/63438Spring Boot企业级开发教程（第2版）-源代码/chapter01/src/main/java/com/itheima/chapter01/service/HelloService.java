package com.itheima.chapter01.service;

import org.springframework.stereotype.Service;
@Service
public class HelloService {
    public void getById(Integer id){
        System.out.println("Service get id:"+id);
    }
}
