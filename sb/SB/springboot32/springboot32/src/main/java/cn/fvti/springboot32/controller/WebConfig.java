package cn.fvti.springboot32.controller;

import cn.fvti.springboot32.interceptor.WebInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    private WebInterceptor webInterceptor;
    @Override
    public void addInterceptors(InterceptorRegistry registry){
        registry.addInterceptor(webInterceptor).addPathPatterns("/**").excludePathPatterns("/aaa");
    }
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
       registry.addViewController("/toLoginPage").setViewName("login");//添加一个接口tologinpage，可以访问到页面login.html
        registry.addViewController("/xxx").setViewName("login");
        registry.addViewController("/aaa").setViewName("login");
    }
}
