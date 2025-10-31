//package cn.fvti.hotel.controller;
//
//import cn.fvti.hotel.service.SendEmailService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import org.thymeleaf.TemplateEngine;
//import org.thymeleaf.context.Context;
//
//@RestController
//public class SendEmailController {
//    @Autowired
//    private SendEmailService sendEmailService;
//    @RequestMapping("/sendMail")
//    public String sendMail(String to,String subject,String text){
//        return sendEmailService.sendSimpleEmail(to,subject,text);
//    }
//    @RequestMapping("/sendComplexMail")
//    public String sendComplexMail(String to) {
//        String subject="试发一个复杂邮件";
//        StringBuilder text=new StringBuilder();
//        String rscId="img001";
//        text.append("<html>")
//                .append("<body><h1>同学们认真学习Spring Boot</h1>")
//                .append("<img src='cid:"+rscId+"'/></body></html>");
//        String rscPath="D:\\email\\img_springboot.jpg";
//        String filePath="D:\\email\\springboot特性.txt";
//        String ms=sendEmailService.sendComplexEmail(to,subject,text.toString(),filePath,rscPath,rscId);
//        return ms;
//    }
//    @Autowired
//    private TemplateEngine templateEngine;//属性最好写在头部
//    @RequestMapping("/sendTemplateEmail")//定义一个发送模板邮件的接口
//    public String sendTemplateEmail(String to){
//        String subject="试发一个模板邮件";
//        Context context=new Context();
//        context.setVariable("username","test");
//        context.setVariable("code","9280134");
//        String emailContext=templateEngine.process("emailTemplate",context);
//        String ms=sendEmailService.sendTemplateEmail(to,subject,emailContext);
//        return ms;
//    }
//}
