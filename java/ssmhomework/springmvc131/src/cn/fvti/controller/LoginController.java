package cn.fvti.controller;

import cn.fvti.pojo.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpSession;

@Controller
public class LoginController {
    @RequestMapping("/login")
    public String toLogin(){
        return "login";//跳转到页面
    }
    @RequestMapping("/check")
    public String check(User user, Model model, HttpSession session){//实现登录功能
        //表单提交的数据会自动给绑定到user
        String username=user.getUsername();//取出用户名
        String password=user.getPassword();//取出密码
        System.out.println(username+password);//测试
        if(username !=null&&username.equals("辛迪")&& password.equals("123456")){
            session.setAttribute("currentUser",user);
            //在session中设置登录成功的标志，实际上就是将用户名放在currentUser
            return "redirect:main";//重定向到主页
        }
        //给出错误返回
        model.addAttribute("msg","用户名或密码错误，请重新登录");
        return "login";
    }
    @RequestMapping("/main")
    public String toMain(){
        return "main";
    }
    @RequestMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
//        让session失效，实际上就是将session中的成功标志删除
        return "redirect:login";
    }
}
