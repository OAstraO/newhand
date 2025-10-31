package 第四章;
//4.1类的继承
// 4.1.1继承的概念
// 4.1.2方法的重写
// 4.1.3super关键字
public class jc {
    public static void main(String[] args) {
        //定义测试类
        Dog dog=new Dog();
        dog.setName("牧羊犬");
        dog.setAge(3);
        dog.setcolor("棕色");
        System.out.println("名称："+dog.getName()+",年龄："+dog.getAge());
        System.out.println("名称："+dog.getName()+",年龄："+dog.getAge()+",颜色是："+dog.getcolor());
        // 4.1.2方法的重写
        dog.shout();

    }
}
//定义Animal1类
class Animal1{
    private String name;
    private int age;
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age=age;
    }
    void shout(){
        System.out.println("动物发出叫声");
    }
}
//定义Dog类继承Animal1类
class Dog extends Animal1{
    private String color;
    public String getcolor() {
        return color;
    }
    public void setcolor(String color){
        this.color=color;
    }
    void shout(){
        System.out.println("汪汪汪");
    }
    //public void shout(){}//重新父类shout方法，扩大了访问权限
    //父类私有，子类可以选择公开。但是，父类公开子类就无法私有
}