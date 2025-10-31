package cn.fvti;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class MonitorHandler implements InvocationHandler {
   private StudentImpl stu;

    public MonitorHandler(StudentImpl stu) {
        this.stu = stu;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
//        生成一个切面对象
        MyAspect myAspect=new MyAspect();
//        执行强制增强
        myAspect.before(method,args);
        Object result=method.invoke(stu,args);
        myAspect.after(method);
        return result;
    }
}

