package cn.fvti.interceptor;

import cn.fvti.pojo.User;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LoginInterceptor implements HandlerInterceptor {
//    要成为一个拦截器，就要实现拦截器接口

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
//        取得会话，等会判断是否登录成功
        HttpSession session=request.getSession();
//        取得访问服务器的路径
        String url=request.getRequestURI();
//        如果路径对就不拦截
        if(url.contains("/login"))return true;
        if(url.contains("/check"))return true;
        User user=(User) session.getAttribute("currentUser");
        if(user!=null){
            return true;
        }else{
            request.setAttribute("msg","你还没登录，请先登录");
            request.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(request,response);
            return false;
        }
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }
}
