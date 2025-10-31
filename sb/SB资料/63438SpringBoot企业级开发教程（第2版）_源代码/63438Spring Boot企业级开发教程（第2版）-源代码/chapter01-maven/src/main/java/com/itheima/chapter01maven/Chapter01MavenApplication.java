package com.itheima.chapter01maven;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
@ServletComponentScan  // 开启基于注解方式的Servlet组件扫描支持
@SpringBootApplication
public class Chapter01MavenApplication  extends SpringBootServletInitializer {
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(Chapter01MavenApplication.class);
    }
    public static void main(String[] args) {
        SpringApplication.run(Chapter01MavenApplication.class, args);
    }
}
/*
@SpringBootApplication
public class Chapter01MavenApplication {
    public static void main(String[] args) {
        SpringApplication.run(Chapter01MavenApplication.class, args);
    }
}
*/


