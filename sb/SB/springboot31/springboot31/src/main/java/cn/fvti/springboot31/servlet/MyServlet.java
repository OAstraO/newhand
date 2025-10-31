package cn.fvti.springboot31.servlet;

import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
@Component//生成对象
public class MyServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       doPost(req,resp);//本方法接收get请求，直接转发给dopost处理
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        req.setCharacterEncoding("UTF-8");//req请求对象
//        resp.setContentType("text/html;charset=utf8");//resp请求、
        PrintWriter out=resp.getWriter();//从相应对象中得到输出的对象
        String name=req.getParameter("username");//表单提交的数据会封装到请求对象中
        String sex=req.getParameter("sex");
        String str1=(String)req.getSession().getAttribute("checkcode");
        String str2=(String) req.getParameter("checkcode");
        if(str1.equals(str2)){
        out.println("你的用户名是："+name+"你的性别是："+sex);
        }else{
            out.println("你输入的验证码有误");
        }
    }
}
