package cn.fvti;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class TestUser2 {
    public static void main(String[] args) {
        ApplicationContext applicationContext=new ClassPathXmlApplicationContext("spring-config.xml");
        User2 user2=applicationContext.getBean("user2", User2.class);
        System.out.println(user2.toString());
    }
}
