package mxdx;
/*本任务将基于任务3-1，
创建三个学生对象，它们的引用变量分别是s1、s2和s3，
首先分别使用s1和s2引用，为name和age赋值，然后调用speak()方法，
最后将s2变量赋值给s3， s3也调用speak()方法。*/
public class cjdx {
    public static void main(String[] args) {
        int age;
        //在main()方法中，创建Student类的第一个对象，其引用变量为s1，使用s1调用name和age变量分别为它们赋值
        Students s1 = new Students("张雷电", 29);
        s1.speak();
        //建Student类的第二个对象，其引用变量为s2，使用s2分别为name和age赋值
        Students s2 = new Students("李风雪",32);
        s2.speak();
        //创建Student类的第三个对象，其引用变量为s3，将s2的值赋给s3，然后使用s3调用speak()方法。
        Students s3=s2;
        s3.speak();
    }
}
class Students {
    String name;
    int age;
    public Students() {
    }
    public Students(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void speak() {
        System.out.println("我的姓名是" + name +",今年"+ age+"岁");
    }
}