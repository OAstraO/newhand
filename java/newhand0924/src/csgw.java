//有1牙刷8.8、2毛巾10.0、3水杯18.8、4苹果12.5和5香蕉15.5   5种
//用户输入商品序号进行商品购买，用户输入购买数量后计算出所需要花费的钱，一次购买结束后要用户输入Y表示继续购买N表示购物结束
import java.util.Scanner;
public class csgw {
    public static void main(String[] args) {
        Scanner sc1=new Scanner(System.in);
        System.out.println("输入要购买的商品序号：");
        int x= sc1.nextInt();

        Scanner sc2=new Scanner(System.in);
        System.out.println("输入要购买数量：");
        int y= sc2.nextInt();
        Scanner sc3=new Scanner(System.in);
        System.out.println("是否继续购买：");
        String l= sc3.nextLine();
        switch(x) {
            case 1:
                double t1 = 8.8 * y;
                System.out.println("所需花费的钱为" + t1);
                break;
            case 2:
                double t2 = 10.0 * y;
                System.out.println("所需花费的钱为" + t2);
                break;
            case 3:
                double t3 = 18.8 * y;
                System.out.println("所需花费的钱为" + t3);
                break;
            case 4:
                double t4 = 12.5 * y;
                System.out.println("所需花费的钱为" + t4);
                break;
            case 5:
                double t5 = 15.5 * y;
                System.out.println("所需花费的钱为" + t5);
                break;
            default:
                System.out.println("你输入的序号有误");
                break;
        }
            if("Y".equals(l)){
                System.out.println("继续购买");
        }else{System.out.println("购物结束");}
    }
}
