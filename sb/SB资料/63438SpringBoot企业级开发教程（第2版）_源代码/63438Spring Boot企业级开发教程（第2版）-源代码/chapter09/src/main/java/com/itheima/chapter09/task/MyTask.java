package com.itheima.chapter09.task;
import org.quartz.JobExecutionContext;
import org.springframework.scheduling.quartz.QuartzJobBean;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class MyTask extends QuartzJobBean {
    DateTimeFormatter fm = DateTimeFormatter.ofPattern("yyyy年MM月dd日 HH:mm:ss");
    @Override
    public void executeInternal(JobExecutionContext context)  {
        System.out.println("MyTask执行，当前时间为："+LocalDateTime.now().format(fm));
    }
}
