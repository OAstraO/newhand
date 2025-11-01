package 第四章;
//4.3抽象类和接口
// 4.3.1抽象类
/*1.包含抽象方法的类必须是抽象类
2.抽象类和抽象方法都要使用abstract关键字声明
3.抽象方法只需声明无需实现
4.一个非抽象类继承了抽象类，该子类就必须实现抽象类中的全部抽象方法*/
// 4.3.2接口
public class jk {
    public static void main(String[] args) {
        Sheep sheep=new Sheep();
        sheep.shout();
        System.out.println("编号："+Animal4.getId());
        Dog1 dog=new Dog1();
        dog.info();
        dog.eat();
        dog.shout();
    }
}
//定义抽象类Animal3
abstract class Animal3{
    //定义抽象方法shout()
    abstract void shout();
}
//定义sheep类继承抽象方法shout（）
class Sheep extends Animal3{
    //实现抽象方法shout（）
    void shout(){
        System.out.println("咩咩咩...");
    }
}
// 4.3.2接口
//定义接口Animal4
interface Animal4{
    int ID=1;
    String NAME="牧羊犬";
    void shout();
    static int getId(){
        return Animal4.ID;
    }
    public void info();
}
interface Action{
    public void eat();
}
//定义Dog类实现Animal4接口和Action接口
class Dog1 implements Animal4,Action {
    //重写Action接口中的抽象方法eat（）
    public void eat() {
        System.out.println("喜欢吃骨头");
    }

    //重写Animal4接口中的抽象方法shout（）
    public void shout() {
        System.out.println("汪汪汪");
    }

    //重写Animal4接口中的抽象方法info（）
    public void info() {
        System.out.println("名称：" + NAME);
    }
}