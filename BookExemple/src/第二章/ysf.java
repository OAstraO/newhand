package 第二章;
//2.3运算符
//2.3.1算数运算符
//2.3.2赋值运算符
//2.3.3比较运算符
//2.3.4逻辑运算符
//2.3.5运算符的优先级

public class ysf {
    public static void main(String[] args) {
        int a=1;
        int b=2;
        int c=3;
        int d;
        //2.3.1算数运算符
        System.out.println(+3);
        System.out.println(-a);
        System.out.println(a+b);
        System.out.println(c-b);
        System.out.println(b*c);
        System.out.println(c/a);
        System.out.println(c%b);
        System.out.println(++b);
        System.out.println(b++);
        System.out.println(--b);
        System.out.println(b--);
        System.out.println(a+b++);
        System.out.println(2510/1000);
        System.out.println(3500/1000*1000);
        //结果的符号取决于%左边的符号
        System.out.println((-5)%3);
        System.out.println(5%(-3));
        System.out.println("________________________");
        //2.3.2赋值运算符
        a+=b;
        System.out.println(a);
        System.out.println(b);
        a-=b;
        System.out.println(a);
        System.out.println(b);
        a*=b;
        System.out.println(a);
        System.out.println(b);
        a/=b;
        System.out.println(a);
        System.out.println(b);
        System.out.println("________________________");
        //2.3.3比较运算符==,!=,>,<,<=,>=
        System.out.println(4==3);
        System.out.println(4!=3);
        System.out.println(4>3);
        System.out.println(4<3);
        System.out.println(4>=3);
        System.out.println(4>=3);
        System.out.println("________________________");
        //2.3.4逻辑运算符 &&：与，并且; ||:或，或者; !:非，表否定
        System.out.println(true&&true);
        System.out.println(true&&false);
        System.out.println(false&&false);
        //可知&&若含一个false则其结果为false
        System.out.println("____________");
        System.out.println(true||true);
        System.out.println(true||false);
        System.out.println(false||false);
        //可知||若含一个true则其结果为true
        System.out.println("____________");
        System.out.println(!true);
        System.out.println(!false);
        //可知！得到的是与之相反的结果
        System.out.println("________________________");
        //2.3.5运算符的优先级
        int g1=b+3*b;
        System.out.println(g1);
        int g2=(b+3)*b;
        System.out.println(g2);
    }
}
