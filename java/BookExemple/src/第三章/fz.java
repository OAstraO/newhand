package 第三章;
//3.3封装性
//3.3.1为什么要封装
// 封装~保护屏障：防止本类的代码和数据被外部程序随机访问
// 类的封装：将对象的状态信息隐藏在对象内部，不允许外部程序直接访问对象的内部信息
//3.3.2如何实现封装
// 用private将类中属性私有化，只能通过setter和getter方法进行设置和获取属性值
public class fz {
    public static void main(String[] args) {
        Student1 stu1 = new Student1();
        stu1.setName("张三");
        stu1.setAge(19);
        stu1.read();
    }
}
class Student1{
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
        if(age<=0){
            System.out.println("你输入的年龄有误");
        }else{
        this.age=age;
    }
    }
    public void read(){
        System.out.println("大家好，我是"+name+",我今年"+age+"岁了");
    }
}