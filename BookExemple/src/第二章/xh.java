package 第二章;
import java.util.Scanner;
//2.3运算符
//2.5.1while循环
//2.5.2do...while循环
//2.5.3for循环
//2.5.4循环嵌套
//2.5.5跳转语句

import java.util.Scanner;

public class xh {
    public static void main(String[] args) {
        //2.5.1while循环
        // 打印从1到5的数字
        int O = 1;
        while (O <= 5) {
            System.out.println(O);
            O++;
        }
        System.out.println("________________________");

        //2.5.2do...while循环
        // 打印从1到5的数字
        int i = 1;
        do {
            System.out.println(i);
            i++;
        } while (i <= 5);
        System.out.println("____");
        //用do...while循环模拟：学完一知识，至少要练习1次
        //定义int型变量count，即练习的次数，初始化值为1
        int count = 1;
        //定义boolean型变量isOK，作为一个标记，表示是否学会，初始化值为false
        boolean isOK = false;
        do {//输出正在练习的次数
            System.out.println("正在进行第" + count + "次练习");
            //判断练习次数不少于3时，表示已学会
            if (count >= 3) {
                isOK = true;
            }//每练习1次，次数自增1
            count++;
        } while (!isOK);//是否学会
        System.out.println("________________________");

        //2.5.3for循环
         /*for(初始化语句;判断条件语句；控制条件语句){
           循环体
        }*/
        // 打印从1到5的数字
        for (int i1 = 1; i1 <= 5; i1++) {
            System.out.println(i1);
        }
        System.out.println("____");
        //计算1~5之间所有数据之和
        int sum = 0; //分析出要求的究竟是哪个如何去定义变量
        for (int p = 1; p <= 5; p++) {
            sum += p;
        }
        System.out.println(sum);
        System.out.println("____");
        //求1-100之间偶数和
        int he = 0;
        for (int q = 1; q <= 100; q++) {
            if (q % 2 == 0) {
                he += q;
            }
        }
        System.out.println("he:" + he);
        System.out.println("____");
        //输出所有的水仙花数
        //w水仙花数是一个三位数
        for (int w = 100; w < 1000; w++) {
            //获取到这个数的个十百分别是什么
            int ge = w % 10;
            int shi = w / 10 % 10;
            int bai = w / 10 / 10 % 10;
            if (ge * ge * ge + shi * shi * shi + bai * bai * bai == w) {
                System.out.println(w);
            }
        }
        System.out.println("____");
        //统计所有水仙花的个数
        //w水仙花数是一个三位数
        int count1 = 0;
        for (int w = 100; w < 1000; w++) {
            int ge = w % 10;
            int shi = w / 10 % 10;
            int bai = w / 10 / 10 % 10;
            if (ge * ge * ge + shi * shi * shi + bai * bai * bai == w) {
                count1++;//水仙花数+1、其他形式：++count  or count=count+1
            }
        }
        System.out.println("水仙花的个数是：" + count1);
        System.out.println("________________________");

        //2.5.4循环嵌套
        //可以通过键盘键入数据长度
        Scanner sc = new Scanner(System.in);
        System.out.println("请录入打印到的值：");
        int a = sc.nextInt();
        //打印九九乘法表,原理同打印杨辉三角等。
        for (int i3 = 1; i3 <= a; i3++) {
            for (int j = 1; j <= i3; j++) {
                //用相应公式
                System.out.print(j + "x" + i3 + "=" + i3 * j + " ");
            }
            System.out.println();
        }
        System.out.println("________________________");

        //2.5.5跳转语句
        for (int a1 = 1; a1 <= 3; a1++) {
            //遍历班级
            for (int b = 1; b <= 10; b++) {
                //遍历改班级的学生
                System.out.println("班级编号为：" + a1 + ",同学编号为" + b);
                if (a1 == 2 && b == 5) {
                    break;
                }
            }
            System.out.println();
            }
        System.out.println("____");
        //逢7必过
        for(int a2=1;a2<=100;a2++){
            //判断数中是否含7（个位/十位）或是为7的倍数（对7取模余数为0）
            //逻辑运算符包含三种：&&：与，并且;||:或，或者;!:非，表否定
            if(a2%10==7||a2/10%10==7||a2%7==0){
                continue;//跳过所有含7和7的倍数的数
            }System.out.println(a2);
        }
    }
}
