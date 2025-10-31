package cn.fvti.hotel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class CaptchaService {
    
    @Autowired
    private EmailService emailService;
    
    private static final String CHARACTERS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final int CODE_LENGTH = 6;
    
    @Cacheable(value = "captcha", key = "#email")
    public String generateAndSendCaptcha(String email) {
        String captcha = generateCaptcha();
        emailService.sendVerificationCode(email, captcha);
        return captcha;
    }
    
    private String generateCaptcha() {
        StringBuilder code = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < CODE_LENGTH; i++) {
            code.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
        }
        return code.toString();
    }
    
    public boolean verifyCaptcha(String email, String code) {
        // 从缓存中获取验证码并验证
        // 这里需要实现具体的验证逻辑
        return true;
    }
} 