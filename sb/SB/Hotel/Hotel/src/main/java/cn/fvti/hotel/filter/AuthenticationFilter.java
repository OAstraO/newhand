package cn.fvti.hotel.filter;

import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@Component
public class AuthenticationFilter implements Filter {

    @Override
    public void destroy() {
        // TODO Auto-generated method stub

    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest)req;

        String uri = request.getRequestURI();

        //确定检测标的
        if(uri.contains("/main") ||uri.contains("/users") ||uri.contains("/hotels")||uri.contains("/rooms")){
            HttpSession session = request.getSession();
            Object loginedUser = session.getAttribute("loginedUser");
            if(loginedUser==null){
                System.out.println("login check fail, goto login!");
                HttpServletResponse response = (HttpServletResponse)res;
                response.sendRedirect("/");
                return;
            }
            else
                System.out.println("login check ok! continue...");
        }

        chain.doFilter(req, res);


    }
    @Override
    public void init(FilterConfig arg0) throws ServletException {
        // TODO Auto-generated method stub

    }

}