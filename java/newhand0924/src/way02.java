import java.util.Scanner;
public class way02 {
    public  static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入a的值（整数型）：");
      int a= sc.nextInt();
        System.out.println("请输入b的值（整数型）：");
      int b= sc.nextInt();
      boolean eg1=compare(a,b);
      System.out.println(eg1);
      System.out.println("________________");
        System.out.println("请输入num1的值（单位L）：");
      long num1= sc.nextLong();
        System.out.println("请输入num2的值（单位L）：");
      long num2= sc.nextLong();
      boolean eg2=compare(num1,num2);
        System.out.println(eg2);
        System.out.println("________________");
        System.out.println("请输入d1的值：");
        double d1= sc.nextDouble();
        System.out.println("请输入d2的值（单位L）：");
        double d2= sc.nextDouble();
        boolean eg3=compare(d1,d2);
        System.out.println(eg3);
        System.out.println("________________");
    }
    public static boolean compare(int a,int b){
        System.out.println("比较int型数据类型");
        return a==b;
    }
    public static boolean compare(long a,long b){
        System.out.println("比较long型数据类型");
        return a==b;
    }
    public static boolean compare(double a,double b){
        System.out.println("比较double型数据类型");
        return a==b;
    }

}
