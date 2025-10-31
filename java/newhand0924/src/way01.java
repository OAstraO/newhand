/*
方法的定义格式
修饰符 返回值类型 方法名（参数类型 参数名1，参数类型 参数名2...）{
方法体语句;
return返回值
}
*/
import java.util.Scanner;
public class way01 {
    public static void main(String[]args){
        //进行简单加法运算
         int x=sum(3,4);
         System.out.println(x);
        System.out.println("_______________________________");
     //通过键盘录入两个数据进行比较
        Scanner sc=new Scanner(System.in);
        System.out.println("请录入第1个整数：");
        int a=sc.nextInt();
        System.out.println("请录入第2个整数：");
        int b=sc.nextInt();
        //调用方法，获取结果并打印
        boolean is=compare(a,b);
        System.out.println(is);
        System.out.println("_______________________________");
     boolean c=compare(10,20);
     System.out.println(c);
        System.out.println("_______________________________");
    }
    public static int sum(int a,int b){
         int c=a+b;
         return c;
    }
    public static  boolean compare(int a,int b){
        return a==b;
    }

}
