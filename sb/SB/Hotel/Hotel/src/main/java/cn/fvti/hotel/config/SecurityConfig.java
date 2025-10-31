package cn.fvti.hotel.config;

import cn.fvti.hotel.filter.AuthenticationFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class SecurityConfig {
    @Bean
    public FilterRegistrationBean getFilter(AuthenticationFilter authenticationFilter){
        FilterRegistrationBean filterRegistrationBean=new FilterRegistrationBean<>(authenticationFilter);

        return filterRegistrationBean;
    }

}