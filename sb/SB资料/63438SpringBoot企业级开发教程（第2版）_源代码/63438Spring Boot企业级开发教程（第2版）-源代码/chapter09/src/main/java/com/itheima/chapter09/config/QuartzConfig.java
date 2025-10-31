/*
package com.itheima.chapter09.config;

import com.itheima.chapter09.task.MyTask;
import org.quartz.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class QuartzConfig {
    @Bean
    public JobDetail jobDetail(){
        //构建Job信息
        return JobBuilder.newJob(MyTask.class)
                .withIdentity("MyTask")     //使用一个唯一标识作为JobDetail的名称
                .storeDurably()                   //任务执行完之后进行保留
                .build();                         //创建JobDetail实例
    }
    @Bean
    public Trigger myTaskTrigger(){
        //创建基于Cron表达式的调度器构建器
        CronScheduleBuilder schedule = CronScheduleBuilder.cronSchedule("* * * * * ?");
        return TriggerBuilder.newTrigger()      //创建TriggerBuilder对象
                .forJob(jobDetail())            //设置要触发的任务
                .withIdentity("MyTaskTrigger")   //设置触发器的唯⼀标识
                .withSchedule(schedule)         //设置触发器使用的调度器构建器
                .build();                       //创建对应的触发器实例
    }
}
*/
