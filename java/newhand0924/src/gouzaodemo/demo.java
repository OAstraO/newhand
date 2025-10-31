package gouzaodemo;
//定义一个类，用来演示构造方法
public class demo {
//无参构造
    public demo(){
        System.out.println("这是一个无参构造");
    }
    //含参构造
    public demo(String name,int quantity){
        this.name=name;
        this.quantity=quantity;
        System.out.println("这是一个含两个参数的参数构造");
    }
    //成员变量
    private String name;
    private int quantity;
    //
}
