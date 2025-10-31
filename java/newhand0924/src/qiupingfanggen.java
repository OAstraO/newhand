import java.util.Scanner;
public class qiupingfanggen {
    public static void main(String[] args) {
        //求平方根，有余数的只保留整数，eg（16的平方根是4，20的平方根整数部分为4）
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入一个数：");
        int number= sc.nextInt();
        for(int i=1;i<=number;i++){
            if(i*i==number){
                System.out.println(number+"的平方根是："+i);
                break;
            }
            else if(i*i>number){
                System.out.println(number+"的平方根整数部分是："+(i-1));
                break;
            }

        }
    }
}
