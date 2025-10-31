package qqq;

public class cjdx {
    public static void main(String[] args) {
        int age;
        //在main()方法中，创建Student类的第一个对象，其引用变量为s1，使用s1调用name和age变量分别为它们赋值
        Student s1 = new Student("张雷电", 29);
        s1.speak();
        //建Student类的第二个对象，其引用变量为s2，使用s2分别为name和age赋值
        Student s2 = new Student("李风雪",32);
        s2.speak();
        //创建Student类的第三个对象，其引用变量为s3，将s2的值赋给s3，然后使用s3调用speak()方法。
        Student s3=s2;
        s3.speak();
    }
}