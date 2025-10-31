import java.util.Scanner;

public class msm {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("请输入需要购买商品:");
        String x=sc.next();     //获取键盘输入
        int money = 20;
        int book = 12;
        int pencil = 1;
        int eraer = 2;
        int coke = 3;
        int lingshi = 5;
        int shengyu = money-book;
        switch (x){
            case "铅笔":
                System.out.println("可以买铅笔"+shengyu/pencil+"个剩余"+shengyu%pencil+"元");
                break;
            case "橡皮":
                System.out.println("可以买橡皮"+shengyu/eraer+"个剩余"+shengyu%eraer+"元");
                break;
            case "可乐":
                System.out.println("可以买可乐"+shengyu/coke+"个剩余"+shengyu%coke+"元");
                break;
            case "零食":
                System.out.println("可以买零食"+shengyu/lingshi+"个剩余"+shengyu%lingshi+"元");
                break;
            default:System.out.println("输入错误");

        }

    }
}