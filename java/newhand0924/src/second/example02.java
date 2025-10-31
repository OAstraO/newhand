package second;
//了解在静态方法中只能访问类的静态成员，而不能访问非静态成员

/*1）编写Example10类，在类中定义两个静态方法staticMethod1()、staticMethod2()，
两个非静态方法nonStaticMethod1()、nonStaticMethod2()
2）在Example10类中，针对定义的四个方法进行互相调用，观察调用情况。*/

public class example02 {
        static void staticMethod1() {
            System.out.println("静态方法1");
        }
        static void staticMethod2() {
            System.out.println("静态方法2");
        }
        void nonStaticMethod1() {
            System.out.println("非静态方法1");
        }
        void nonStaticMethod2() {
            System.out.println("非静态方法2");
        }
        public static void main(String[] args) {
       }
}
//2、对静态方法staticMethod1()进行修改，
// 在方法中访问静态方法staticMethod2()。
// 在main()方法中调用静态方法staticMethod1()，代码如下所示：
class Example10{
    static void staticMethod1() {
        System.out.println("静态方法1");
        staticMethod2();
    }
    static void staticMethod2() {
        System.out.println("静态方法2");
    }
    void nonStaticMethod1() {
        System.out.println("非静态方法1");
    }
    void nonStaticMethod2() {
        System.out.println("非静态方法2");
    }
    public static void main(String[] args) {
        Example10.staticMethod1();
    }
}
//4、在staticMethod1()方法中，将代码“nonStaticMethod1()”注释掉，并对非静态方法nonStaticMethod1()进行修改，在方法中分别调用静态方法statiMethod1()和非静态方法nonStaticMethod2()。在main()方法中创建Example09的实例对象，调用nonStaticMethod1()方法，代码如下所示：
class Example0{
    static void staticMethod1() {
        System.out.println("静态方法1");
        // nonStaticMethod1();
    }
    static void staticMethod2() {
        System.out.println("静态方法2");
    }
    void nonStaticMethod1() {
        System.out.println("非静态方法1");
        staticMethod1();
        nonStaticMethod2();
    }
    void nonStaticMethod2() {
        System.out.println("非静态方法2");
    }
    public static void main(String[] args) {
        Example10 e = new Example10();
        e.nonStaticMethod1 ();
    }
}
