package com.itheima.chapter09.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.concurrent.Future;

@Service
public class AsyncTaskService {
    @Async
    public void sendSMS() throws InterruptedException {
        System.out.println(LocalDateTime.now().withNano(0) +" 开始调用短信验证码业务方法");
        Long startTime = System.currentTimeMillis();
        Thread.sleep(5000);
        Long endTime = System.currentTimeMillis();
        System.out.println(LocalDateTime.now().withNano(0) +" 短信验证码业务方法执行完毕");
        System.out.println("执行短信业务总耗时：" + (endTime - startTime)+"毫秒");
    }
    @Async
    public Future<Integer> salesStatistics(String area) throws InterruptedException {
        System.out.println(LocalDateTime.now().withNano(0) +" 开始统计【"+area+"】的销售额");
        Long startTime = System.currentTimeMillis();
        int  time=new Random().nextInt(5)+1;
        Thread.sleep(time*1000);
        Long endTime = System.currentTimeMillis();
        System.out.println(LocalDateTime.now().withNano(0) +area+" 地区销售额统计完毕");
        int m=time+1000;
        System.out.println(area+"销售："+m+"元，统计总耗时：" + (endTime - startTime)+"毫秒");
        return new AsyncResult<Integer>(m);
    }
}
