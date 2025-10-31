import java.util.Scanner;
public class ninenine {
    public static void main(String[]args){
        //可以通过键盘键入数据长度
       Scanner sc=new Scanner(System.in);
        System.out.println("请录入打印到的值：");
        int a=sc.nextInt();
        //打印九九乘法表,原理同打印杨辉三角等。
        //先打印的里层for循环，再打印外层的
        for (int i=1;i<=a;i++){
            for (int j=1;j<=i;j++){
                //用相应公式进行拼接
                System.out.print(j+"x"+i+"="+i*j+" ");
            }
            System.out.println();

        }
        System.out.println("______________________________________");
        System.out.println();
        //打印1-10
        for(int q=1;q<=10;q++){
            System.out.print(q+" ");
        }
        System.out.println();
        System.out.println("______________________________________");
        //打印10行1-10
        for(int w=1;w<=10;w++){
            for(int q=1;q<=10;q++){
                System.out.print(q+" ");
            }
            System.out.println();
        }

    }
}
