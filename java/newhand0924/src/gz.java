//从键盘录入3名观众的姓名进行存储再总览（遍历）然后随机抽取
import java.util.Scanner;
public class gz {
    public static void main(String[] args) {
        String[]gz=new String[3];
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入第一位观众的姓名：");
        gz[0]=sc.next();
        System.out.println("请输入第二位观众的姓名：");
        gz[1]=sc.next();
        System.out.println("请输入第三位观众的姓名：");
        gz[3]=sc.next();
        for (int i=0;i< gz.length;i++){
            System.out.println(gz[i]);
        }
    }
}
