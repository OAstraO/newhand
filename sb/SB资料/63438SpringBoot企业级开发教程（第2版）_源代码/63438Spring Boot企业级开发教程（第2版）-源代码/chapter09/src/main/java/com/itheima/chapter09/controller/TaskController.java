package com.itheima.chapter09.controller;

import com.itheima.chapter09.service.AsyncTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.concurrent.Future;

@RestController
public class TaskController {
    @Autowired
    private AsyncTaskService taskService;

    @RequestMapping("/sendSMS")
    public String sendSMS() throws InterruptedException {
        taskService.sendSMS();
        return LocalDateTime.now().withNano(0) + " 成功调用短信验证码服务";
    }

    @RequestMapping("/statistics")
    public String salesStatistics() throws Exception {
        Long st = System.currentTimeMillis();
        //统计北京地区的销售金额
        Future<Integer> f1 = taskService.salesStatistics("北京");
        //统计上海地区的销售金额
        Future<Integer> f2 = taskService.salesStatistics("上海");
        //获取统计结果，并累加
        Integer result = f1.get()+f2.get();
        Long et = System.currentTimeMillis();
        System.out.println("统计总计："+result+"元,控制层调用总耗时："+(et-st)+"毫秒");
        return LocalDateTime.now().withNano(0) + " 成功执行销售金额统计";
    }
}
