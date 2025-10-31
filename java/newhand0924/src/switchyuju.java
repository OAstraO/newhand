import java.util.Scanner;
public class switchyuju {
    public static void main(String[] args) {
        //需求：键盘录入星期数，显示今天的减肥活动
        //创建键盘录入对象
        Scanner sc=new Scanner(System.in);
        //给出提示
        System.out.println("请输入一个星期数：");
        int week=sc.nextInt();//等待用户录入数据
        //周一跑步，周二游泳，周三慢走，周四动感单车，周五拳击，周六爬山，周日好好吃一顿
        switch(week){
            case 1:
                System.out.println("今天的减肥活动:跑步");
                break;
            case 2:
                System.out.println("今天的减肥活动:游泳");
                break;
            case 3:
                System.out.println("今天的减肥活动:慢走");
                break;
            case 4:
                System.out.println("今天的减肥活动:动感单车");
                break;
            case 5:
                System.out.println("今天的减肥活动:拳击");
                break;
            case 6:
                System.out.println("今天的减肥活动:爬山");
                break;
            case 7:
                System.out.println("今天的减肥活动:好好吃一顿");
                break;
            default:
                System.out.println("输入错误");
        }
    }
}