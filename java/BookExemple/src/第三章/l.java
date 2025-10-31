package 第三章;
//3.1面向对象的思想(1.封装性，2.继承性，3.多态性)
//3.2类与对象
//3.2.1类的定义
// 类是对象的抽象，用于描述一组对象的共同特征和行为。
// 成员变量（对象属性）：描述对象的特征。
// 成员方法：描述对象的行为。
//3.2.2对象的创建与使用
//3.2.3对象的引用传递
//3.2.4访问控制(private,default,protected,public)

public class l {
    public static void main(String[] args) {
        //3.2.2对象的创建与使用
        Student stu1 = new Student();
        Student stu2 = new Student();
        Student stu3 =null;
        stu1.name="小白";
        stu1.read();
        stu2.name="小黑";
        stu2.read();
        //3.2.3对象的引用传递
        stu3=stu2;
        stu2.age=20;
        stu3.age=22;
        stu3.read();
    }
}
    //3.2.1类的定义
// 类是对象的抽象，用于描述一组对象的共同特征和行为。
// 成员变量（对象属性）：描述对象的特征。
// 成员方法：描述对象的行为。
    //定义一个学生类
    class Student{
        // 定义成员变量
        String name;
        int age;
        String sex;
        // 定义成员方法
        void read(){
            //定义局部变量
            int age=10;
            System.out.println("大家好，我是"+name+",我今年"+age+"岁了,我正在看书!");
            System.out.println("--------------------");
            System.out.println("大家好，我是"+this.name+",我今年"+this.age+"岁了,我正在看书!");
        }
    }