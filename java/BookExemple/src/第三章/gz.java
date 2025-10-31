package 第三章;
//3.4构造方法
// 可以在实例化对象时为这个对象赋值
//3.4.1定义构造方法
/*1.必须与类名一致
2.构造方法名称前不能有任何返回值类型的声明
3.不能在构造方法中使用return返回一个值,但是可以单独写return语句作为方法的结束*/
// 3.4.2构造方法的重载
public class gz {
    public static void main(String[] args) {
        System.out.println("声明对象");
        Student2 stu=null;
        System.out.println("实例化对象");
        stu=new Student2();
        Student2 stu1= new Student2("张三");
        Student2 stu2 = new Student2("张三",22);
        stu1.read();
        stu2.read();

    }
}
class Student2 {
    private String name;
    private int age;
    //无参构造
    public Student2(){
        System.out.println("这是一个无参构造");
    }
    public Student2(String n){
        name=n;
        System.out.println("这是一个含1个参的构造");
    }
    public Student2(String n, int a){
        name=n;
        age=a;
        System.out.println("这是一个含2个参的构造");
    }
    public void read() {
        System.out.println("大家好，我是" + name + ",我今年" + age + "岁了");
    }
}