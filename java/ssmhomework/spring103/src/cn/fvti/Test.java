package cn.fvti;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args){
        ApplicationContext applicationContext=new ClassPathXmlApplicationContext("spring-config.xml");
        UserController usercontroller=(UserController) applicationContext.getBean("userController");
        usercontroller.save();
    }
}