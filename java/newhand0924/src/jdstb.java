//jd>b;st>jd;b>st
// 1>3,2>1,3>2
//5局赢的次数多的一方为赢家
import java.util.Random;
import java.util.Scanner;
public class jdstb {
    public static void main(String[] args) {
        int jd=1;
        int st=2;
        int b=3;
        int count1=0;
        int count2=0;
        int x=0;
        do{
            Random r = new Random();
            //玩家输入
            Scanner sc = new Scanner(System.in);
            System.out.println("1:剪刀,2:石头,3:布;请输入一个数");
            int wj = sc.nextInt();
            //电脑生成
            int r1 = r.nextInt(3) + 1;
            System.out.println(r1);
            if (wj == r1) {
                System.out.println("平局");
                x++;
            } else if (wj == 1 && r1 == 2) {
                System.out.println("电脑赢了");
                count2++;
                x++;
            } else if (wj == 1 && r1 == 3) {
                System.out.println("玩家赢了");
                count1++;
                x++;
            } else if (wj == 2 && r1 == 1) {
                System.out.println("玩家赢了");
                count1++;
                x++;
            } else if (wj == 2 && r1 == 3) {
                System.out.println("电脑赢了");
                count2++;
                x++;
            } else if (wj == 3 && r1 == 1) {
                System.out.println("电脑赢了");
                count2++;
                x++;
            } else if (wj == 3 && r1 == 2) {
                System.out.println("玩家赢了");
                count1++;
                x++;
            }
        }while (x<5);
        if(count1>count2){
            System.out.println("最终玩家赢了,赢了"+count1+"局");
        }else{
            System.out.println("最终电脑赢了,赢了"+count2+"局");
        }
    }
}
