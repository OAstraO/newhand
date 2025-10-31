package cn.fvti;
import java.lang.reflect.Proxy;
public class Test {
    public static void main(String[] args) {
        StudentImpl student=new StudentImpl();
        Student proxy=(Student) Proxy.newProxyInstance(student.getClass().getClassLoader(),
                student.getClass().getInterfaces(),new MonitorHandler(student));
        proxy.say("你好，欢迎来福职");
        proxy.say("小样，不要说脏话");
    }
}
