package cn.fvti;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

//这个对象为切面
@Aspect
//生成对象
@Component
public class Police {
//    切面
//    前置增强
    @Before(value = "execution(* cn.fvti.*.*(..))")
    public void before(JoinPoint point){
        Man man =(Man) point.getTarget();
        System.out.println("Police found "+man.getName()+" is chatting on  "+point.getSignature().getName());
    }
}
