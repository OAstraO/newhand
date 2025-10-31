package com.itheima.chapter09;

import com.itheima.chapter09.service.SendEmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@SpringBootTest
class Chapter09ApplicationTests {
    @Autowired
    private SendEmailService sendEmailService;
    @Test
    public void sendSimpleMailTest() {
        String to="1175559518@qq.com";
        String subject="【纯文本邮件测试】";
        String text="Spring Boot纯文本邮件发送内容测试.....";
        // 调用邮件发送方法
        sendEmailService.sendSimpleEmail(to,subject,text);
    }
    @Test
    public void sendComplexEmailTest() {
        String to="1175559518@qq.com";
        String subject="【复杂邮件】";
        // 定义邮件正文内容
        StringBuilder text = new StringBuilder();
        text.append("<html><head></head>");
        text.append("<body><h1>祝大家元旦快乐！</h1>");
        // cid为固定写法，rscId自定义的资源唯一标识
        String rscId = "img001";
        text.append("<img src='cid:" +rscId+"'/></body>");
        text.append("</html>");
        // 指定静态资源文件和附件路径
        String rscPath="E:\\email\\newyear.png";
        String filePath="E:\\email\\元旦放假注意事项.txt";
        // 发送复杂邮件
        sendEmailService.sendComplexEmail(to,subject,text.toString(),
                filePath,rscId,rscPath);
    }
    @Autowired
    private TemplateEngine templateEngine;
    @Test
    public void sendTemplateEmailTest() {
        String to="1175559518@qq.com";
        String subject="【验证码邮件】";
        // 使用模板邮件定制邮件正文内容
        Context context = new Context();
        context.setVariable("username", "黑马");
        context.setVariable("code", "456123");
        // 使用TemplateEngine设置要处理的模板页面
        String emailContent = templateEngine.process("emailTemplate_vercode", context);
        // 发送模板邮件
        sendEmailService.sendTemplateEmail(to,subject,emailContent);
    }
}
