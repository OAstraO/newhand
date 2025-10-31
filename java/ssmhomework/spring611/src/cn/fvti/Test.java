package cn.fvti;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Test {
    public static void main(String[] args) {
        /*car car=new car();
//        car.run();
        Engine engine=new Engine();//生成发动机对象
        car.setEngine(engine);//将生成的发动机对象注入到car中
        Tire tire=new Tire();
        car.setTire(tire);
        car.run();*/
        //配置文件spring-config.xml，加载到spring容器applicationContext
        ApplicationContext applicationContext=new ClassPathXmlApplicationContext("spring-config.xml");
        //从容器中取出car这个bean对象
        car car=applicationContext.getBean("car",car.class);
        car.run();
    }
}
