package cn.fvti.springboot91.controller;

import cn.fvti.springboot91.service.MyAsync;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.Future;

@RestController//控制器，返回json数据
public class MyAsyncController {
    @Autowired
    private MyAsync myAsync;//自动注入发送短信的对象
    @RequestMapping("/sendSMS")
    public String sendSMS()throws Exception{
        Long startTime=System.currentTimeMillis();
        myAsync.sendSMS();
        Long endTime=System.currentTimeMillis();
        return "短信已经发送到了您的手机，耗时"+(endTime-startTime)+"毫秒";
    }
    //进行调用
    @RequestMapping("/computeStat")
    public String computeStat()throws Exception{
        Long startTime=System.currentTimeMillis();
        Future<String>stringFuture1=myAsync.Fuzhousta();
        Future<String>stringFuture2=myAsync.xiamensta();
        System.out.println(stringFuture1.get());
        System.out.println(stringFuture2.get());
        Long endTime=System.currentTimeMillis();
        return "已经完成福州和厦门的销售数据统计，共耗时"+(endTime-startTime)+"毫秒";
    }
}
