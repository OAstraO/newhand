package com.itheima.chapter01;

import com.itheima.chapter01.service.HelloService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
public class ServiceTest {
    @Autowired
    private HelloService helloService;
    @Test
    void testService() {
        helloService.getById(13);
    }
}
