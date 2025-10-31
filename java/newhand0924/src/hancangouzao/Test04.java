package hancangouzao;
class Student{
    String name;
    int age;
    public Student(){
        System.out.println("这是一个无参构造");
    }
    public Student(String name){
        System.out.println("这是含一个参的构造");
    }
    //带参构造
    public Student(String name,int age){
        this.name=name;
        this.age=age;
        System.out.println("这是含两个参的构造");
    }
    public void read(){
        System.out.println("学生的名字是："+name+", 学生的年龄是："+age);
    }
}
public class Test04 {
    public static void main(String[] args) {
        Student s1=new Student();
        Student s2=new Student("xxxx");
        Student s3=new Student("nnnn",20);
        s1.read();
        s2.read();
        s3.read();
    }
}
