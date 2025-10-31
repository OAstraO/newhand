package com.itheima;

import com.itheima.domain.Consumer;
import com.itheima.domain.User;
import com.itheima.service.MyService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ImportResource;
import org.springframework.core.env.Environment;

@SpringBootTest

class Chapter02ApplicationTests {
    @Autowired
    private MyService myService;
    @Autowired
    private Consumer consumer;
    @Autowired
    private User user;
    @Autowired
    private Environment env;
    @Test
    void wiredTest() {
        System.out.println(consumer);
    }
    @Test
    void evnTest() {
        System.out.println("consumer.username="+env.getProperty("consumer.username"));
        System.out.println("consumer.age="+env.getProperty("consumer.age"));
        System.out.println("consumer.hobby="+env.getProperty("consumer.hobby"));
        System.out.println("consumer.subject="+env.getProperty("consumer.subject"));
    }
    @Test
    void confTest() {
        System.out.println(consumer);
    }
    @Test
    void propTest() {
        System.out.println(user);
    }

    @Test
    void beanTest() {
        myService.getById("18");
    }
}
