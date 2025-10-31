import java.util.Scanner;
public class qiushey {
    public static void main(String[] args) {
        //求商和余数（都是正数，且不超过int的范围），不使用乘法，除法和%
        //给定两个整数，被除数和除数
        //公式：被除数/除数=商...余数
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入被除数的值：");
        int bcs= sc.nextInt();
        System.out.println("请输入除数的值：");
        int cs= sc.nextInt();
        //统计相减次数
        int count=0;
        //被除数大于除数就一直循环
        while(bcs>=cs){
            bcs=bcs-cs;
            //减一次统计数＋1
            count++;
        }
        System.out.println("余数为："+bcs);
        System.out.println("商为："+count);
    }
}
