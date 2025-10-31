package hancangouzao;
/*1）定义一个Student类，该类有一个age属性，在类中定义一个有参数的构造方法，该参数用于为age属性赋值。
2）编写一个测试类Test03，在main()方法中通过有参构造方法创建一个对象。
打印该对象age属性的值*/
class Students{
    int age;
    //带参构造
    public Students(int age){
        this.age=age;
        System.out.println("学生的年龄是："+age);
    }
}
/*1、比如new Student(20)语句调用了有参的构造方法Student(int mAge)，
动态地将20传递给了age属性。和普通方法一样，构造方法中同样可以接收多个参数，
只要在使用new关键字创建对象时，传入数量相同和类型一致的参数，就可以自动地调用对应的构造方法。
2、思考一下：在Test03的main()方法中是否能够使用new Student()创建对象呢？
答案是否定的，
因为new Student()会调用无参的构造方法，而本任务的Student类中并没有定义无参的构造方法。
有些同学肯定会问，之前的Student类都没有定义无参的构造方法，却能使用new Student()创建对象，
本任务为什么不行呢？
这是因为一个类中如果没有定义构造方法，系统会默认为其分配一个方法体为空的无参构造方法，
而一旦定义了构造方法，系统就不再提供默认的构造方法。
本任务中由于我们定义了一个有参的构造方法，
所以系统不会默认分配无参的构造方法，
此时如果通过new Student()去调用无参的构造方法，程序就会发生错误。*/
public class Test03 {
    public static void main(String[] args) {
        new Students(20);
    }
}
