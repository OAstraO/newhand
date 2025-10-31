package cn.fvti.hotel.controller;

import cn.fvti.hotel.config.VersionInfo;
import cn.fvti.hotel.domain.User;
import cn.fvti.hotel.exception.ApplicationException;
import cn.fvti.hotel.service.UserService;
import cn.fvti.hotel.service.SendEmailService;
import cn.fvti.hotel.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

@Controller//声明这里专门处理请求
public class SecurityController {
    @Autowired
    private UserService userService;// 查住户信息的同事

    @Autowired
    private SendEmailService sendEmailService;

    @Autowired
    private TemplateEngine templateEngine;

    @Autowired
    private OperationLogService operationLogService;

    @GetMapping("/")
    public String toLogin(Model model)throws Exception{
        model.addAttribute("foot", VersionInfo.buildFooterStr());// 给页面显示底部信息
        return "login.html";// 访问/时，返回登录页面的表格
    }

    @GetMapping("/register")
    public String toRegister(Model model) {
        model.addAttribute("foot", VersionInfo.buildFooterStr());
        return "register.html";
    }
    @PostMapping("/register")
    public String register(User user, Model model, HttpServletRequest request) throws Exception {
        try {
            // 1. 检查账号是否已存在
            if (userService.isUserNoExists(user.getUserNo())) {
                throw new ApplicationException("账号已存在，请选择其他账号");
            }

            // 2. 设置默认密码
            user.setUserPwd("123456");

            // 3. 验证账号格式
            if (user.getUserNo() == null || !user.getUserNo().matches("\\d{6}")) {
                throw new ApplicationException("账号必须是6位数字！");
            }

            // 4. 验证姓名格式
            if (user.getUserName() == null || !user.getUserName().matches("[\u4e00-\u9fa5]+")) {
                throw new ApplicationException("姓名必须是中文！");
            }

            // 5. 创建用户
            userService.createUser(user);

            // 6. 记录注册操作
            operationLogService.logOperation(
                    user.getUserNo(),
                    user.getUserName(),
                    "用户注册",
                    "新用户注册成功",
                    request.getRemoteAddr()
            );

            // 7. 发送注册成功邮件
            String subject = "注册成功 - 蓝海启航酒店管理系统";
            Context context = new Context();
            context.setVariable("username", user.getUserName());
            context.setVariable("userNo", user.getUserNo());
            String emailContent = templateEngine.process("registerNotification", context);
            sendEmailService.sendTemplateEmail("1991456972@qq.com", subject, emailContent);

            // 8. 添加成功消息并返回登录页面
            model.addAttribute("successMsg", "注册成功！默认密码为：123456");
            return "login"; // 直接返回登录页面，让用户可以立即登录
        } catch (ApplicationException e) {
            model.addAttribute("errMsg", e.getMessage());
            return "register"; // 注册失败，回到注册页面并显示错误
        }
    }

    @PostMapping("/login")
//    Spring MVC 框架中处理用户登录的方法
    public String login(User user, Model model, HttpSession session, HttpServletRequest request) throws Exception{
        //System.out.println(user);
        try{
            user = userService.checkUser(user.getUserNo(), user.getUserPwd());// 让同事查住户系统，验证账号和密码
            session.setAttribute("loginedUser", user); // 给用户发一张临时门禁卡

            // 发送登录通知邮件
            String subject = "登录通知 - 蓝海启航酒店管理系统";
            Context context = new Context();
            context.setVariable("username", user.getUserName());
            context.setVariable("userNo", user.getUserNo());
            String emailContent = templateEngine.process("loginNotification", context);
            sendEmailService.sendTemplateEmail("1991456972@qq.com", subject, emailContent);

            // 记录登录操作
            operationLogService.logOperation(
                user.getUserNo(),
                user.getUserName(),
                "用户登录",
                "用户成功登录系统",
                request.getRemoteAddr()
            );

        }catch(ApplicationException e){// 如果账号密码错了
            model.addAttribute("errMsg", e.getMessage());// 告诉用户哪里错了
            return "login";// 重新填表
        }

        return "redirect:/main";// 验证通过，访问主界面
    }

    @GetMapping("/main")
    public String toMain(Model model) throws Exception{
        model.addAttribute("foot", VersionInfo.buildFooterStr());// 主页底部显示版本信息
        return "home.html";
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) throws Exception{
        session.removeAttribute("loginedUser");// 收回临时门禁卡
        session.invalidate();// 让门禁卡彻底失效

        return "redirect:/";
    }
}
