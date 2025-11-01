package 第四章;
//4.6内部类
// 4.6.1成员内部类
// 4.6.2局部内部类
// 4.6.3静态内部类
// 4.6.4匿名内部类 格式animalshout( new AAnimal(){} );
public class nl {
    public static void main(String[] args) {
        Outer outer=new Outer();//实例化外部类对象
        Outer.Inner inner=outer.new Inner();//实例化内部类对象
        inner.show1();//在内部类中访问外部类
        outer.test2();//在外部类中访问内部类，需要通过外部类创建内部类对象
        //外部类名.内部类名 变量名=new 外部类名().new 内部类名();
        // 4.6.3静态内部类格式 外部类名.静态内部类名 变量名=new 外部类名(). 静态内部类名();

        String name="小花";//JDK8的新特性

        //调用animalshout()方法
        // 4.6.4匿名内部类，将实现AAnimal接口的匿名内部类作为animalshout()方法的参数
        animalshout(new AAnimal(){
            //在匿名内部类中重写shout()方法
            public void shout(){
                System.out.println(name+"喵喵喵，喵喵喵。。。");
            }
        }  );

    }
    public static void animalshout(AAnimal an){
        an.shout();
    }
}

class Outer {
    //可以定义成员变量、方法、类（内部类）
    //在成员变量前面加static就是 静态变量
    int m = 0;//外部成员变量
    //定义一个成员方法test（）
    void test1() {
        System.out.println("外部类成员方法test1()");
    }


    //定义一个成员内部类Inner
    //在成员内部类前面加上static就是 4.6.3静态内部类
    class Inner {
        int n = 1;//内部成员变量

        void show1() {
            //在成员内部类的方法中访问外部类的成员变量m
            System.out.println("成员内部类的方法中访问外部成员变量m=" + m);
            test1();//调用外部方法
        }

        void show2() {
            System.out.println("内部成员方法show2()");
        }
    }


    //外部类方法test2
    void test2() {

        //定义一个局部（方法）内部类
        class Inner1{
            int n1=1;
              void show3(){
                 System.out.println("局部成员方法show3()");
                //在局部内部类方法中访问外部类的成员变量
                System.out.println("局部内部类方法中访问外部成员变量m=" + m);
                test1();
            }
        }

        Inner inner = new Inner();
        Inner1 inner1 = new Inner1();
        //外部方法调用内部成员变量
        System.out.println("内部成员变量n=" + inner.n);
        System.out.println("局部成员变量n1=" + inner1.n1);
        inner.show2();//调用内部方法
        inner1.show3();
    }
}

//创建接口
interface AAnimal{
    void shout();
}