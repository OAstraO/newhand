package mxdx;
import java.util.Scanner;
/*在面向对象的思想中最核心就是对象，在程序中创建对象的前提是需要定义一个类。
    本任务将设计一个表示学生的类，该类具有表示姓名的属性name、表示年龄的属性age，具有表示说话行为的方法speak()，
    该方法用于输出学生的姓名和年龄。*/

//使用class关键字定义一个表示学生类型的类，类名为Student。
public class dyxsl {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Student s1=new Student(scan.next(),scan.nextInt());
        s1.speak();
    }
}
class Student {
    //定义两个成员变量name和age，分别用来表示姓名和年龄。
    String name;
    int age;

    //在Student类中定义一个表示说话行为的speak()方法，用于输出学生的姓名和年龄。
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
        void speak () {
            System.out.println("学生的姓名是" + name + ",年龄是" + age);
        }

}