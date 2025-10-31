package cn.fvti;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestHelloSpring {
    public static void main(String[]args){
        //读取配置文件
        ApplicationContext applicationContext=new ClassPathXmlApplicationContext("spring-config.xml");
        HelloSpring helloSpring=(HelloSpring) applicationContext.getBean("helloSpring");
        helloSpring.show();
    }
}
