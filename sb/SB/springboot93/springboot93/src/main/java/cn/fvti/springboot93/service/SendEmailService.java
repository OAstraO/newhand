package cn.fvti.springboot93.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.internet.MimeMessage;
import java.io.File;

@Service
public class SendEmailService {
    @Autowired
    private JavaMailSender mailSender;
    @Value("${spring.mail.username}")
    private String from;

    public String sendSimpleEmail(String to, String subject, String text) {
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setFrom(from);
        simpleMailMessage.setTo(to);
        simpleMailMessage.setSubject(subject);
        simpleMailMessage.setText(text);
        try {
            mailSender.send(simpleMailMessage);
        } catch (Exception e) {
            e.printStackTrace();
            return "简单邮件发送失败";
        }
        return "简单邮件发送成功";
    }

    public String sendComplexEmail(String to, String subject, String text, String filePath, String rscPath, String rscId) {
        MimeMessage mimeMessage = mailSender.createMimeMessage();//生成一个复杂的邮件
        try {
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);//生成一个复杂的邮件助手，true有附件
            helper.setFrom(from);
            helper.setTo(to);
            helper.setText(text, true);//true表示信的内容是html结构
            FileSystemResource resource = new FileSystemResource(new File(rscPath));//指向图片位置
            helper.addInline(rscId, resource);//将图片加入到邮件中，位置由id指定
            FileSystemResource file = new FileSystemResource(new File(filePath));//指向附件位置
            String fileName = filePath.substring(filePath.lastIndexOf(File.separator));//根据分割符取得附近的名字
            helper.addAttachment(fileName, file);//将附件加入邮件中
            mailSender.send(mimeMessage);//发送
            return "发送复杂邮件成功";
        } catch (Exception e) {
            e.printStackTrace();
            return "发送复杂邮件失败";
        }
    }
    //定义发送模板邮件的方法
    public String sendTemplateEmail(String to,String subject,String content){
        MimeMessage mimeMessage=mailSender.createMimeMessage();//生成多媒体邮件
        try{
            MimeMessageHelper helper=new MimeMessageHelper(mimeMessage,true);//生成邮件助手
            helper.setFrom(from);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(content,true);
            mailSender.send(mimeMessage);
            return "模板邮件发送成功";
        }catch (Exception e){
            e.printStackTrace();
            return "发送邮件失败了";
        }
    }
}