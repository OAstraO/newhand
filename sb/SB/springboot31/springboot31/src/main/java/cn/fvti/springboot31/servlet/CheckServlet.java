package cn.fvti.springboot31.servlet;

import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

@Component
public class CheckServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       doPost(req, resp);//直接调用下面的dopost方法
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       Random r=new Random();//生成随机对象
       int x;
       do{
           x=r.nextInt(10000);//生成10000以内的随机数，四位
       }while(x<1000);//不足四位就重新生成
       String randomStr=""+x;//在整数前加上一个空的字符串，就变成了字符串的随机数
        HttpSession session= req.getSession();//取得会话对象，生存期长
        session.setAttribute("checkcode",randomStr);//将随机数保存在会话对象中
        BufferedImage bi=new BufferedImage(70,20,BufferedImage.TYPE_INT_RGB);
        Graphics2D g=bi.createGraphics();
        g.setColor(Color.BLACK);//设置画笔的颜色为黑色
        g.drawRect(0,0,100,30);//画出图片的边框
        g.setColor(Color.white);//设置画笔颜色为白色
        g.fillRect(0,0,98,28);//内部填充成白色的
        g.setColor(Color.BLUE);
        g.setFont(new Font(Font.SERIF,Font.BOLD,16));//设置字体，加粗，字号
        g.drawString(randomStr,18,20);//在图纸上画出随机数
        for(int i=0;i<10;i++)//画出10条干扰线
            g.drawLine(r.nextInt(100),r.nextInt(30),r.nextInt(100),r.nextInt(30));
        ImageIO.write(bi,"JPG",resp.getOutputStream());
    }
}
