import java.util.Scanner;

public class xsc {
    public static void main(String[] args) {
        //编写5个商品数据
        double toothbrush =8.8;//牙刷价格
        double towel =10.0;//毛巾价格
        double cup =18.8;//水杯价格
        double apple =12.5;//苹果价格
        double banana =15.5;//香蕉价格
        //2.展示数据
        System.out.println("----------黑马小商城---------");
        System.out.println("1.牙刷价格是"+toothbrush+"元");
        System.out.println("2.毛巾价格是"+towel+"元");
        System.out.println("3.水杯价格是"+cup+"元");
        System.out.println("4.苹果价格是"+apple+"元");
        System.out.println("5.香蕉价格是"+banana+"元");
        //3.循环接收购买数据
        Scanner sc  = new Scanner(System.in);
        String  flag ="Y";
        while("Y".equals(flag)){
            System.out.println("请输入购买商品的序号");
            int id = sc.nextInt();
            //重复变量
            int count=0;
            double money=0;

            switch(id){
                case 1:
                    System.out.println("请输入购买牙刷的数量");
                    count = sc.nextInt();
                    money =count*toothbrush;
                    System.out.println("您购买牙刷"+count+"个。一共花费"+money+"元");
                    System.out.println("继续输入请输入Y，结束请输入N");
                    flag = sc.next();
                    break;
                case 2:
                    System.out.println("请输入购买毛巾的数量");
                    count = sc.nextInt();
                    money =count*towel;
                    System.out.println("您购买毛巾"+count+"个。一共花费"+money+"元");
                    System.out.println("继续输入请输入Y，结束请输入N");
                    flag = sc.next();
                    break;
                case 3:
                    System.out.println("请输入购买水杯的数量");
                    count = sc.nextInt();
                    money =count*cup;
                    System.out.println("您购买水杯"+count+"个。一共花费"+money+"元");
                    System.out.println("继续输入请输入Y，结束请输入N");
                    flag = sc.next();
                    break;
                case 4:
                    System.out.println("请输入购买苹果的数量");
                    count = sc.nextInt();
                    money =count*apple;
                    System.out.println("您购买苹果"+count+"个。一共花费"+money+"元");
                    System.out.println("继续输入请输入Y，结束请输入N");
                    flag = sc.next();
                    break;
                case 5:
                    System.out.println("请输入购买香蕉的数量");
                    count = sc.nextInt();
                    money =count*banana;
                    System.out.println("您购买香蕉"+count+"个。一共花费"+money+"元");
                    System.out.println("继续输入请输入Y，结束请输入N");
                    flag = sc.next();
                    break;
                default:
                    System.out.println("你输入的序号有误");
                    break;
            }
        }
        System.out.println("期待您的下次光临");
    }

}