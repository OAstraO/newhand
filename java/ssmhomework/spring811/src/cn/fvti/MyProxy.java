package cn.fvti;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

//JDK代理类
public class MyProxy implements InvocationHandler {
//    声明目标类接口
    private UserDao userDao;
//创建代理方法
    public  Object createProxy(UserDao userDao){
        this.userDao=userDao;
//        类加载器
        ClassLoader classLoader =MyProxy.class.getClassLoader();
//        被代理对象实现的所有接口
        Class[] classes=userDao.getClass().getInterfaces();
//        使用代理类进行增强，返回的是代理对象
        return Proxy.newProxyInstance(classLoader,classes,this);
    }
//proxy被代理的对象
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
//        创建切面对象
        MyAspect myAspect=new MyAspect();
//        前增强
        myAspect.check_Permissions();
//        在目标类上调用方法，并传入参数
        Object obj=method.invoke(userDao,args);
//        后增强
        myAspect.log();
        return obj;
    }
}
