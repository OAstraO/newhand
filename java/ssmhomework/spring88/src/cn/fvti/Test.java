package cn.fvti;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Test {
    public static void main(String[] args) {
ApplicationContext applicationContext =new ClassPathXmlApplicationContext("spring-config.xml");
User1 user1=applicationContext.getBean("user1", User1.class);
System.out.println(user1);
    }
}
