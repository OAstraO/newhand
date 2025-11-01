package 第三章;
//3.5this关键字
// 3.5.1使用this关键字调用本类中的属性
// 3.5.2使用this关键字调用成员方法
// 3.5.3使用this关键字调用本类的构造方法

public class gjz {
    public static void main(String[] args) {
        Student3 stu1 = new Student3("张三",22);
        stu1.read();
    }
}
class Student3{
    private String name;
    private int age;
    //定义构造方法
    public Student3(){
        // 3.5.1使用this关键字调用本类中的属性
        System.out.println("实例化了一个新的对象");
    }
    public Student3(String name, int age){
        // 3.5.3使用this关键字调用本类的构造方法
        this();
        // 3.5.1使用this关键字调用本类中的属性
        this.name=name;//不加this不会赋值成功
        this.age=age;//构造方法的参数名称跟对象成员变量名称相同
    }
    public void OpenMouth() {
        System.out.println("大家好！！！！！" );
    }
    public void read() {
        System.out.println("大家好，我是" + name + ",我今年" + age + "岁了");
        // 3.5.2使用this关键字调用成员方法
        this.OpenMouth();
    }
}