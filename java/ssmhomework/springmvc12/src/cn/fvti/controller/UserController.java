package cn.fvti.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import javax.servlet.http.HttpServletRequest;

@Controller
public class UserController {
    @RequestMapping("/checkUser")
    public String check(HttpServletRequest request,Model model,String username){
        String str=request.getParameter("userid");
//        从login.jsp取出指定数据到这里，并另取名字
        System.out.println("表单提交的数据已经绑定到服务器中"+str+username);
        if("202312046503303".equals(str)&"zxt".equals(username)) {
            model.addAttribute("u",username);
           return "success.jsp";
        }else{
            model.addAttribute("msg","查无此学号，请重新输入");
            return "login.jsp";
        }
    }
}
