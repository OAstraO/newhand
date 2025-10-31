package com.itheima.chapter09.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
@Service
public class ScheduledTaskService {
    DateTimeFormatter fm = DateTimeFormatter.ofPattern("yyyy年MM月dd日 HH:mm:ss");
        private Integer count1 = 1;
        private Integer count2 = 1;
        private Integer count3 = 1;
        @Scheduled(fixedRate = 2000)
        public void fixedRateScheduledTask() {
            System.out.println("【1】fixedRate第"+count1+"次执行，当前时间为："
                    + LocalDateTime.now().format(fm));
            count1++;
        }
        @Scheduled(fixedDelay = 1000)
        public void fixedDelayScheduledTask() throws InterruptedException {
           System.out.println("【2】fixedDelay第"+count2+"次执行，当前时间为："
                   + LocalDateTime.now().format(fm));
            count2++;
           Thread.sleep(2000);
        }
        @Scheduled(cron = "* * * * * ?")
        public void cronScheduledTask(){
            System.out.println("【3】cron第"+count3+"次执行，当前时间为："
                    + LocalDateTime.now().format(fm));
            count3++;
        }
}
