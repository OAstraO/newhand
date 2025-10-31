package cn.fvti;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext applicationContext=new ClassPathXmlApplicationContext("spring-config.xml");
        student student=(student)applicationContext.getBean("stu");
        student.say("你好，欢迎来到福州");
        student.say("sbsbsbsb,有病吧你这sb");
    }
}
