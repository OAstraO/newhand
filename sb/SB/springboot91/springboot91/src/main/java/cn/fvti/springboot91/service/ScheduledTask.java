package cn.fvti.springboot91.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;

//定时任务
@Service
public class ScheduledTask {
    private static final SimpleDateFormat dateformat=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private Integer count1=1;
    private Integer count2=2;
    private Integer count3=3;
//    @Scheduled(fixedRate = 6000)
    //6s执行一次下面的方法
    public void camera()throws Exception{
        System.out.println(String.format(String.format("摄像头第" + count1 + "次抓拍，抓拍时间为" + dateformat.format(new Date()))));
        count1++;
        Thread.sleep(3000);//抓拍一次3s
    }

//    @Scheduled(fixedDelay = 6000)
//    public void camera2()throws Exception{
//        System.out.println(String.format(String.format("摄像头第" + count2 + "次抓拍，抓拍时间为" + dateformat.format(new Date()))));
//        count2++;
//        Thread.sleep(3000);//抓拍一次3s
//    }


    @Scheduled(cron = "6 * * * * *") //6s执行一次下面的方法 秒分时，日月周
    public void camera3()throws Exception{
        System.out.println(String.format(String.format("摄像头第" + count3+ "次抓拍，抓拍时间为" + dateformat.format(new Date()))));
        count3++;
    }

}
