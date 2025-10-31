package com.itheima.chapter03.web;



import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Configuration;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import java.io.IOException;
@AutoConfiguration
@WebFilter("/first")
public class MyFilter  implements Filter {
    @Override
    public void doFilter(ServletRequest requ, ServletResponse resp, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("处理请求前的处理");
        filterChain.doFilter(requ,resp);
        System.out.println("处理请求后的处理");
    }
}
