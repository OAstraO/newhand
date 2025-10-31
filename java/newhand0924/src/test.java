//导包
import java.util.Scanner;
public class test {
    //测试圆
    public static void main(String[] args) {
         Scanner input=new Scanner(System.in);
         System.out.println("请输入半径：");
        qiuyuanmianji v=new qiuyuanmianji();//创建对象
        v.setR(input.nextInt());
        v.diaplay();
        input.close();

    }
}
