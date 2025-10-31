//导包！！
import java.util.Random;
import java.util.Scanner;
public class RandomDemo {
    public static void main(String[]args) {
        //创建Random的对象
        Random r = new Random();
        for (int x = 1; x <= 10; x++) {
            int number = r.nextInt(10);
            System.out.println("number" + number);
        }
        System.out.println("_________________");
        //系统产生一个1-100之间的随机数，请猜出这个数是多少
        //获取指定范围的随机数
        int number1 = r.nextInt(100) + 1;  //r.nextInt(100)即0~99
        //键盘录入我们要猜的数据并接收
        //创建键盘录入对象
        Scanner sc = new Scanner(System.in);
        //提示用户录入要猜的数据并接收
        //进行比较，给出相应提示(知道次数和范围用for循环，知道某一个特定值用while)
        while(true){
            System.out.println("请录入您要猜的数字（1-100）：");
            int guessNum = sc.nextInt();
            if (guessNum > number1) {
                System.out.println("猜大了");
            } else if (guessNum < number1) {
                System.out.println("猜小了");
            } else {
                System.out.println("猜对了");
                break;
            }
        }
    }
}
