//package cn.fvti.config;
//
//import cn.fvti.interceptor.ResourcesInterceptor;
//import java.util.List;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.PropertySource;
//import org.springframework.web.servlet.config.annotation.DefaultServletHandlerConfigurer;
//import org.springframework.web.servlet.config.annotation.EnableWebMvc;
//import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
//import org.springframework.web.servlet.config.annotation.ViewResolverRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
//@Configuration
//@PropertySource({"classpath:ignoreUrl.properties"})
//@ComponentScan({"cn.fvti.controller"})
//@EnableWebMvc
//public class SpringMvcConfig implements WebMvcConfigurer {
//    @Value("#{'${ignoreUrl}'.split(',')}")
//    private List<String> ignoreUrl;
//
//    public SpringMvcConfig() {
//    }
//
//    @Bean
//    public ResourcesInterceptor resourcesInterceptor() {
//        return new ResourcesInterceptor(this.ignoreUrl);
//    }
//
//    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(this.resourcesInterceptor()).addPathPatterns(new String[]{"/**"}).excludePathPatterns(new String[]{"/css/**", "/js/**", "/img/**"});
//    }
//
//    public void configureDefaultServletHandling(DefaultServletHandlerConfigurer configurer) {
//        configurer.enable();
//    }
//
//    public void configureViewResolvers(ViewResolverRegistry registry) {
//        registry.jsp("/admin/", ".jsp");
//    }
//}
