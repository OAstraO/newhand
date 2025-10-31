package second;
/*当多个对象存储的数据相同时，可以使用静态变量的方式存储。
例如，有一个Student类具有name、className属性，
请根据该类创建出三个Student对象，
并将这些对象的className值都设置为“三年级二班”。  */

//1）定义Student类，并在类中定义name和className属性。
class Student{
    String name;
    String className;
}
/*2）编写测试类Example01，
 在main()方法中创建三个学生对象，
 并分别为这些对象的name和className属性赋值，
 然后输出这些对象的name和className值。*/
public class example01 {
    public static void main(String[] args) {
            Student s1 = new Student();
            s1.name = "张三";
            s1.className = "三年级二班";

            Student s2 = new Student();
            s2.name = "李四";
            s2.className = "三年级二班";

            Student s3 = new Student();
            s3.name = "王五";
            s3.className = "三年级二班";

            System.out.println("我的名字是" + s1.name + ",来自" + s1.className);
            System.out.println("我的名字是" + s2.name + ",来自" + s2.className);
            System.out.println("我的名字是" + s3.name + ",来自" + s3.className);
    }
}
//3、对Student类进行修改，代码如下所示：(以下皆用students代替student)
class Students {
    String name;
    static String className;
}
	//4、对Example08类进行修改，代码如下所示：（避免冲突，略写public）
class Example08 {
    public static void main(String[] args) {
        Students.className = "三年级二班";
        Students s1 = new Students();
        s1.name = "张三";
        Students s2 = new Students();
        s2.name = "李四";
        Students s3 = new Students();
        s3.name = "王五";

        System.out.println("我的名字是" + s1.name + ",来自" + s1.className);
        System.out.println("我的名字是" + s2.name + ",来自" + s2.className);
        System.out.println("我的名字是" + s3.name + ",来自" + s3.className);
    }
}


/*定义一个Person类，
 在类中定义两个String类型的成员变量name和nationality(国籍)，
 变量nationality使用static关键字修饰为静态变量，其值为“中国”。*/
// 定义Example09类，在类的main()方法中创建Person类的两个实例对象，并打印出这两个对象的姓名和国籍。
class Person {
    String name;
    static String nationality = "中国";
}
class Example09{
    public static void main(String[] args) {
        Person lily = new Person();
        lily.name = "丽丽";
        Person lucy = new Person();
        lucy.name = "露西";
        System.out.println(lily.name + "的国籍是" + lily.nationality);
        System.out.println(lucy.name + "的国籍是" + lucy.nationality);
    }
}