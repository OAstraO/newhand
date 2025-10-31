package cn.fvti.springboot61;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
//自动开启缓存管理
@EnableCaching
@SpringBootApplication
public class Springboot61Application {

    public static void main(String[] args) {
        SpringApplication.run(Springboot61Application.class, args);
    }

}
