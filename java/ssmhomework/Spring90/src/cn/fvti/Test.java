package cn.fvti;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Test {
    public static void main(String[] args) {
        ApplicationContext applicationContext=new ClassPathXmlApplicationContext("spring-config.xml");
        UserService userService=applicationContext.getBean("userService",UserServiceImpl.class);
        boolean flag=userService.login("zxt","123456");
        if(flag){
            System.out.println("登录成功");
        }
    }
}
