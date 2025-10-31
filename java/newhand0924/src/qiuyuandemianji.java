//PPT上的作业示例
//1.导包
import java.util.Scanner;

public class qiuyuandemianji{
    //圆(Circle)类，具有两个double属性，即pi(圆周率)和r(圆半径)
    static final float pi=3.14f;
    public static void main (String[]args){
        float fRadius;
        float fArea=0;
        //给出提示
        System.out.println("请输入半径：");
        //2.创建键盘录入对象
        Scanner sc=new Scanner(System.in);
        //3.接受数据
        fRadius= sc.nextFloat();
        fArea=pi*fRadius*fRadius;
        //把圆的面积求出
        System.out.println("半径为“+fRadius+”的圆面积为"+fArea);
         }
}
