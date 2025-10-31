//编写一个父类
//若父类使用public,则其子类不可使用private(所有比public权限小的)
class Animal{
    //定义属性
    private String name;
    private int age;
    //定义动物的叫法
    void shout(){
        System.out.println("动物发出叫声");
    }

    //对其属性进行获取并设置
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
}



//定义子类去继承父类
class dog extends Animal{}//此处暂时不写代码（与cat类作对比）


class cat extends Animal{
    //重写父类中shout()方法，扩大访问权限
    public void shout(){
        super.shout();//调用父类中的shout()方法
        System.out.println("喵喵喵");//自己的叫声
    }
    //进一步定义cat的其他属性
    private String color;
    //对其属性进行获取并设置
    public String getColor(){
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}

public class jicheng {
    public static void main(String[] args) {
        //对dog实例化
        dog d1=new dog ();
        d1.setName("hhhhhhh");
        d1.shout();//输出所继承的父类  动物发出叫声
        System.out.println("dog的名字是"+d1.getName());//输出 dog的名字是hhhhhhh
        System.out.println("________________");
        //对cat实例化
        cat c1=new cat();
        c1.setName("ccccc");
        c1.setColor("blue");
        c1.shout();//输出 喵喵喵
        System.out.println("cat的名字是"+c1.getName()+"它的颜色是"+c1.getColor());//输出 cat的名字是ccccc它的颜色是blue

    }
}
