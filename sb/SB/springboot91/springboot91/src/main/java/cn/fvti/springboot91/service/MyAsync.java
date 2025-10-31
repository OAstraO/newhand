package cn.fvti.springboot91.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.Future;

@Service
public class MyAsync {
    @Async//异步执行
    public void sendSMS()throws Exception{//定义一个异步方法执行发送信息SMS
        System.out.println("准备开始发送短信");
        Long startTime=System.currentTimeMillis();
        Thread.sleep(10000);
        Long endTime=System.currentTimeMillis();
        System.out.println("完成短信发送，一共耗时"+(endTime-startTime)+"毫秒");
    }

    @Async//异步执行
    public Future<String> Fuzhousta()throws Exception{
        System.out.println("准备开始计算福州的销售数据");
        Long startTime=System.currentTimeMillis();
        Thread.sleep(10000);
        Long endTime=System.currentTimeMillis();
        return new AsyncResult<String>("福州销售数据已经完成统计，一共耗时"+(endTime-startTime)+"毫秒");
    }

    @Async//异步执行
    public Future<String> xiamensta()throws Exception{
        System.out.println("准备开始计算厦门的销售数据");
        Long startTime=System.currentTimeMillis();
        Thread.sleep(15000);
        Long endTime=System.currentTimeMillis();
        return new AsyncResult<String>("厦门销售数据已经完成统计，一共耗时"+(endTime-startTime)+"毫秒");
    }

}
