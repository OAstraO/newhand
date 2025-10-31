//导包
import java.util.Scanner;
public class way001 {
    //定义一个方法，能够实现四则运算的功能
    public static void main(String[]args){
        String condition="";
        //编写一个类
        //定义一个方法，设置3个参数，2个数字为int型，1个符号为char型
        //用键盘键入2个参数和1个符号
        Scanner sc=new Scanner(System.in);
        System.out.println("请录入第1个整数：");
        int a=sc.nextInt();
        //Scanner没有提供返回char类型数据的方法，采用字符串charAt（0）去代替
        System.out.print("请输入运算符：");
        String s = sc.next();
        char f = s.charAt(0);
        System.out.println("请录入第2个整数：");
        int b=sc.nextInt();
        way(a,b,f);
        System.out.println("-------------------------");
        //用if选择语句根据传入的参数进行不同的运算
        }
        //如果传入的符号不包含在加减乘除四个符号中，则输出“符号错误”
        //测试在main方法中调用方法计算5*3的结果，测试方法是否成功运算出正确结果
    public static void way(int a,int b,char f){ //定义一个方法，设置3个参数，2个数字为int型，1个符号为char型
        //用if选择语句根据传入的参数进行不同的运算
        if(f=='+'){
            int sum=a+b;
            System.out.println("结果为"+sum);

        } else if(f=='-'){
            int cha=a-b;
            System.out.println("结果为"+cha);
        }else if(f=='*'){
            int ji=a*b;
            System.out.println("结果为"+ji);
        }else if(f=='/'){
            int shang=a/b;
            System.out.println("结果为"+shang);
        }else{
            System.out.println("符号错误");
        }
    }
}
