
public class xx {

    public static void main(String[] args) {
        // write your code here
        Student s1= new Student();
        s1.name="黄芪大鼻噶";
        s1.read();
        Student s2=s1;
        s2.age=100;
        s1.read();
        Student s3=new Student();
        s3.name="玉皇大土豆";
        s3.sex="女";
        s3.age=120;
        s3.run();
        s3.read();
        Student s4=s3;
        s4.run();
        s4.read();
    }
}
class Student{
    String name;
    int age=18;
    String sex;
    void read(){
        System.out.println("大家好，我是"+name+age+"岁，我会后空翻！");
    }
    void run(){
        int age=30;
        System.out.println("大家好，我"+name+age+"岁，我在奔跑");
    }
}