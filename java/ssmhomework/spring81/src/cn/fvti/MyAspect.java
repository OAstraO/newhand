package cn.fvti;
import java.lang.reflect.Method;
public class MyAspect {
    public void before(Method method,Object[]args){
        System.out.println("方法"+method.getName()+"开始执行了");
        for(int i=0;i< args.length;i++){
            args[i]=((String)args[i]).replace("小样","**");
        }
    }

    public void after(Method method) {
        System.out.println("方法"+method.getName()+"已经执行结束了");
    }
}
