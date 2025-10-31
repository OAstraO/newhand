package cn.fvti.hotel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class ScheduleService {
    
    @Autowired
    private EmailService emailService;
    
    // 每天凌晨2点执行
    @Scheduled(cron = "0 0 2 * * ?")
    public void dailyReport() {
        // 发送每日报告邮件
        // 这里可以添加具体的业务逻辑
    }
    
    // 每小时执行一次
    @Scheduled(fixedRate = 3600000)
    public void hourlyCheck() {
        // 执行定期检查
        // 这里可以添加具体的业务逻辑
    }
    
    // 每周一早上8点执行
    @Scheduled(cron = "0 0 8 ? * MON")
    public void weeklyReport() {
        // 发送周报邮件
        // 这里可以添加具体的业务逻辑
    }
} 