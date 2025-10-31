package cn.fvti;
//切面类 去监视

public class MyAspect {
//    前置
    public void check_Permissions(){
        System.out.println("模拟检查权限");
    }
//    后置
    public void log(){
        System.out.println("模拟记录日志");
    }
}
