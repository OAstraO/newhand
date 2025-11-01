package 第二章;
//2.4.1 if
//2.4.2三元
//2.4.3switch条件语句

public class xz {
    public static void main(String[] args) {
        int x=5;
        //2.4.1 if
        if(x<=9){
            x++;
        }
        System.out.println(x);
        System.out.println("___");
        //用if...else判断奇偶
        int num=19;
        if (num%2==0){
            System.out.println("这个数是一个偶数");
        }else{
            System.out.println("这个数是一个奇数");
        }
        System.out.println("___");
        //if...else if...else
        int age=9;
        if(age<=7){
            System.out.println("他还是一个小孩子");
        }else if(age>7&&age<=17){
            System.out.println("他是未成年人");
        }else{
            System.out.println("他是成年人");
        }
        System.out.println("________________________");
        //2.4.2三元运算符
        int x1=0;
        int x2=1;
        int x3=2;
        int x4=3;
        int max=x1>x2?x1:x2;
        System.out.println(max);
        System.out.println("___");
        int y=x1>x2?x1:x3>x4?x3:x4;
        //从右往左  int y=x1>x2?x1:(x3>x4?x3:x4);
        System.out.println(y);
        System.out.println("________________________");
        //2.4.3switch条件语句
        int week=3;
        switch(week){
            case 1:
                System.out.println("周一");
                break;
            case 2:
                System.out.println("周二");
                break;
            case 3:
                System.out.println("周三");
                break;
            case 4:
                System.out.println("周四");
                break;
            case 5:
                System.out.println("周五");
                break;
            case 6:
                System.out.println("周六");
                break;
            case 7:
                System.out.println("周日");
                break;
            default:
                System.out.println("输入错误");
                break;
        }
        System.out.println("___");
        switch(week){
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("今天是工作日");
                break;
            case 6:
            case 7:
                System.out.println("今天是休息日");
                break;
            default:
                System.out.println("输入错误");
                break;
        }
    }
}
