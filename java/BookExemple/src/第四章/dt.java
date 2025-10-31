package 第四章;
//4.4多态（1.方法的重载2.对象的多态性~方法重写）
// 4.4.2对象类型的转换(向上（自动）：子→父,向下：父→子)
// 4.4.3instanceof关键字
public class dt {
    public static void main(String[] args) {
        Animal5 an1=new Cat1();
        Animal5 an2=new Dog2();
        an1.shout();
        an2.shout();
        Cat2 cat=new Cat2();
        Animal6 an=cat;//向上转型
        cat.shout();
        cat.eat();
        //先向上转型才能完成向下转型
        Animal6 ann=new Dog3();
        Dog3 dog=(Dog3)ann;
        dog.eat();
        dog.shout();
    }
}
//定义抽象类Animal5
abstract class Animal5{
    //定义抽象方法shout()
    abstract void shout();
}
//定义非抽象类Animal6
class Animal6{
    public void shout(){
        System.out.println("喵喵...");
    }
}
//定义Cat1类继承Animal5类
class Cat1 extends Animal5{
    //实现shout方法
    public void shout(){
        System.out.println("喵喵喵");
    }
}
//定义Cat2类继承Animal6类
class Cat2 extends Animal6{
    //重写shout方法
    public void shout(){
        System.out.println("喵喵喵，喵~喵~喵~");
    }
    public void eat(){
        System.out.println("eat fish");
    }
}
//定义Dog2类继承Animal5类
class Dog2 extends Animal5{
    //实现shout方法
    public void shout(){
        System.out.println("汪汪汪");
    }
}
//定义Dog3类继承Animal6类
class Dog3 extends Animal6{
    //重写shout方法
    public void shout(){
        System.out.println("汪~汪~汪");
    }
    public void eat(){
        System.out.println("eat bone");
    }
}