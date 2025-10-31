package com.itheima.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")    // 指定生效的环境
public class DevDBConnector implements DBConnector {
    @Override
    public void configure() {
        System.out.println("dev数据库配置环境");
    }
}