package cn.fvti;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class TestHelloSpring {
 /*   ApplicationContext applicationContext=new ClassPathXmlApplicationContext("spring-config.xml");
//   HelloSpring helloSpring=*/
 //初始化spring容器，加载applicationContext.xml配置
 ApplicationContext applicationContext=new
         ClassPathXmlApplicationContext("applicationContext.xml");
    //通过容器获取配置中helloSpring的实例
    HelloSpring helloSpring=
            (HelloSpring)applicationContext.getBean("helloSpring");
}
