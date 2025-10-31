package cn.fvti.hotel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendVerificationCode(String to, String code) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("your-email@qq.com");
        message.setTo(to);
        message.setSubject("蓝海启航酒店管理系统 - 验证码");
        message.setText("您的验证码是: " + code + "\n验证码有效期为5分钟，请勿泄露给他人。");

        mailSender.send(message);
    }

    public void sendPasswordReset(String to, String newPassword) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("your-email@qq.com");
        message.setTo(to);
        message.setSubject("蓝海启航酒店管理系统 - 密码重置");
        message.setText("您的新密码是: " + newPassword + "\n请登录后立即修改密码。");

        mailSender.send(message);
    }
}