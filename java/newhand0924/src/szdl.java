import java.util.Scanner;
public class szdl {
    public static void main(String[] args) {
        //正确的
        String R1="ABC";
        String R2="123";
    //计算用户录入次数
        int count=0;
        for(int i=0;i<3;i++) {
    //录入用户所键入的
    Scanner sc=new Scanner(System.in);
    System.out.println("录入一串字符串");
    String st1=sc.next();
    System.out.println("录入一串数字");
    String st2=sc.next();
            count++;
//输入的.等于(正确的)
        //System.out.println(st1.equals(R1));
    //对二者进行比较
        if (st1.equals(R1)&&st2.equals(R2)) {
            System.out.println("第"+(i+1)+"输入正确");
            break;
        } else {
            System.out.println("第"+(i+1)+"输入错误");
        }
    }
        /*System.out.println("_______________");
        System.out.println(count);*/
    }
}

