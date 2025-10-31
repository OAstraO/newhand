package cn.fvti;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;

public class MyAscept {
//    切入学生对象
    public void before(JoinPoint joinpoint){
//        前置增强
        System.out.println("方法"+joinpoint.getSignature().getName()+"开始执行了");
    }
    public void after(JoinPoint joinPoint){
//        后置增强
        System.out.println("方法"+joinPoint.getSignature().getName()+"执行结束了");
    }
//    环绕增强
    public void interceptor(ProceedingJoinPoint joinPoint) throws Throwable{
        System.out.println("方法"+joinPoint.getSignature().getName()+"开始执行了");
        Object[]args=joinPoint.getArgs();
        for (int i=0;i<args.length;i++){
            args[i]=((String)args[i]).replace("sb","**");
        }
        joinPoint.proceed(args);
    }
}
