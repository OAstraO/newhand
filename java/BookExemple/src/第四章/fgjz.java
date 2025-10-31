package 第四章;
//4.2final关键字（可以去声明类、属性、方法）
//类不能有子类，方法不能被子类重写，变量是常量不可修改
// 4.2.1final关键字修饰类
// 4.2.2final关键字修饰方法
// 4.2.3final关键字修饰变量
public class fgjz {
    public static void main(String[] args) {
        Dog dog=new Dog();
        final int AGE=19;//第一次可以赋值
        //AGE=8;//再次赋值会报错
    }
}
//使用final关键字修饰Animal
final class Animal{}
//Dog类无法继承final修饰的Animal，会报错
//class Dog extends Animal{}
class Animal2{
    //使用final关键字修饰shout（）方法
    public final void shout(){}
}
//定义Cat类继承Animal2类
class Cat extends Animal2{
    //重写Animal 类shout（）方法(因为用了final修饰shout方法所以没办法被重写，会报错)
    //public void shout(){}
}
