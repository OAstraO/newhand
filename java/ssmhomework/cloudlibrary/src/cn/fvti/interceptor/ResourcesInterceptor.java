//自定义拦截器
package cn.fvti.interceptor;

import cn.fvti.pojo.User;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Iterator;
public class ResourcesInterceptor extends HandlerInterceptorAdapter {
    //任意角色都能访问的路径
    private List<String> ignoreUrl;
    public ResourcesInterceptor(List<String> ignoreUrl) {
        this.ignoreUrl = ignoreUrl;
    }
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
       User user =(User)request.getSession().getAttribute("USER_SESSION");
        //获取请求的路径
        String uri=request.getRequestURI();
        //已登录，放行
//        if (uri.indexOf("login")>=0){
//            return true;
//        }
        //如果用户是已登录状态，判断访问的资源是否有权限
        if (user != null) {
            //如果是管理员，放行
            if ("ADMIN".equals(user.getRole())) {
                return true;
            }
            //如果是普通用户
            else if (!"ADMIN".equals(user.getRole())) {
                Iterator var6 = this.ignoreUrl.iterator();
                while(var6.hasNext()) {
                    String url = (String)var6.next();
                    if (uri.indexOf(url) >= 0) {
                        return true;
                    }
//                for (String url : ignoreUrl) {
//                    //访问的资源不是管理员权限的资源，放行
//                    if (uri.indexOf(url) >= 0) {
//                        return true;
//                    }
                }
            }
        }
        //对用户登录的相关请求，放行
        if (uri.indexOf("login") >= 0) {
            return true;
        }
        //其他情况跳转到登录界面
        request.setAttribute("msg","请先登录");
        request.getRequestDispatcher("login").forward(request,response);
        return false;
    }
}
