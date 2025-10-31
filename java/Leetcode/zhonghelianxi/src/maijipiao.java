import java.util.Scanner;
/*机票价格按照淡季旺季、头等舱和经济舱*/
//输入机票原价、月份和头等舱或经济舱
//旺季（5-10月）头等舱9折，经济舱8.5折
//淡季（11-次年4月）头等舱7折，经济舱6.5折
//列两个if else
public class maijipiao {
    public static void main(String[] args) {
        //输入机票原价、月份和头等舱或经济舱
        //录入键盘
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入机票原价：");
        int price= sc.nextInt();
        System.out.println("请输入月份：");
        int month= sc.nextInt();
        //用数字去指代
        System.out.println("请输入类型代码,0：头等舱，1：经济舱：");
        int type= sc.nextInt();
        if (month>=5||month<=10){//旺季
            if(type==0){//头等舱9折
                price=(int)(price*0.9);
                System.out.println("您在旺季购买的头等舱票价为："+price);
            }
            else{//经济舱8.5折
                price=(int)(price*0.85);
                System.out.println("您在旺季购买的经济舱票价为："+price);
                 }
        }
        else if((month>=1&&month<=4)||(month>=11&&month<=12)){//淡季
            if(type==0){
                price=(int)(price*0.7);
                System.out.println("您在淡季购买的头等舱票价为："+price);
            }
            else {
                price=(int)(price*0.65);
                System.out.println("您在淡季购买的经济舱票价为："+price);
            }
        }
        else{
            System.out.println("您录入的月份不存在");
        }
    }
}
