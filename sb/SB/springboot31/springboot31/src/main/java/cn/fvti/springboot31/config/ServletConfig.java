package cn.fvti.springboot31.config;

import cn.fvti.springboot31.filter.MyFilter;
import cn.fvti.springboot31.servlet.CheckServlet;
import cn.fvti.springboot31.servlet.MyServlet;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;


@Configuration//配置文件，用于将类向SpringBoot容器注册
public class ServletConfig {
    @Bean//servlet生成的对象向SpringBoot容器注入，注册成bean
    public ServletRegistrationBean getServlet(MyServlet myServlet){
        ServletRegistrationBean registrationBean=new ServletRegistrationBean(myServlet,"/myServlet");
        return registrationBean;
    }
    @Bean//servlet生成的对象向SpringBoot容器注入，注册成bean
    public ServletRegistrationBean getServlet2(CheckServlet checkServlet){
        ServletRegistrationBean registrationBean=new ServletRegistrationBean(checkServlet,"/checkServlet");
        return registrationBean;
    }
    @Bean//过滤器向springboot注册，成为bean
    public FilterRegistrationBean getFilter(MyFilter myFilter){
        FilterRegistrationBean filterRegistrationBean=new FilterRegistrationBean(myFilter);
        filterRegistrationBean.setUrlPatterns(Arrays.asList("/myServlet"));
        return filterRegistrationBean;
    }
}
