package 第三章;
//3.6代码块（普通代码块，构造块，静态代码块，同步代码块）
// 3.6.1普通代码块
// 3.6.2构造块
public class dmk {
    public static void main(String[] args) {
        // 3.6.1普通代码块
        {
            int age = 19;
            System.out.println("这是普通代码块 age：" + age);

        }
        int age=30;
        System.out.println("age：" + age);
        Student4 stu1 = new Student4();
        Student4 stu2 = new Student4();
    }
}
class Student4{
    // 3.6.2构造块
    String name;
    {
        System.out.println("我是构造代码块。" );
    }
    //构造方法
    public Student4() {
        System.out.println("我是Student4类的构造方法。" );
    }
}
