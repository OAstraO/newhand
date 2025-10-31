package cn.fvti.springboot91;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@EnableAsync
@SpringBootApplication
public class Springboot91Application {

    public static void main(String[] args) {
        SpringApplication.run(Springboot91Application.class, args);
    }

}
