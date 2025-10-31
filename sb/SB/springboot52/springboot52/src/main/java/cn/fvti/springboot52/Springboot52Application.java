package cn.fvti.springboot52;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@MapperScan("cn.fvti.springboot52.dao")//自动扫描，起效果
@SpringBootApplication
public class Springboot52Application {

    public static void main(String[] args) {
        SpringApplication.run(Springboot52Application.class, args);
    }

}
