//使用关键字implements实现Inter接口中的方法。
/*1）设计名为Inter的接口，接口中定义一个初始值为20的num常量和method()抽象方法。
   2）编写Inter接口的实现类InterImpl，使用implements关键字实现接口中的方法。
   3）编写测试类Example10，测试类中对接口的实现类进行实例化，并调用接口中的方法。*/
//编写接口Inter，InterImpl类使用implements实现了接口
interface Inter{
    //接口中定义一个初始值为20的num常量和method()抽象方法。
    int num=20;
    void method();
}
//编写Inter接口的实现类InterImpl
class InterImpl implements Inter{
    void show(){
        System.out.println(num);
    }
    public void method() {
        System.out.println("InterImpl method");
    }
}
//编写测试类
public class jiekou {
    public static void main(String[] args) {
        //通过实现类实例化
        InterImpl jk1 = new InterImpl();
        jk1.show();
        jk1.method();
    }
}
