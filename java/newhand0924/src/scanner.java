//第一步：导包
import java.util.Scanner;
public class scanner {
    public static void main(String[] args) {
        //第二步：创建键盘录入对象
        Scanner sc=new Scanner(System.in);
        //给出提示
        System.out.println("请输入一个整数：");
        //第三步：接受数据
        int i=sc.nextInt();//等待用户录入数据
        //输出获取的数据
        System.out.println("i:"+i);
    }
}
