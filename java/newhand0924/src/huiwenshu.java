import java.util.Scanner;
public class huiwenshu {
    public static void main(String[] args) {
        //创建录入对象
        Scanner sc=new Scanner(System.in);
        //录入一个数字去判断它是不是回文数
        System.out.println("请输入一个数据：");
        int i=sc.nextInt();
        //临时存储原数据
        int temp=i;
        //最终翻转过来的数据
        int num=0;
        while(i!=0){
            //从右往左获取一个数字（取模）
            int ge=i%10;
            System.out.println(ge);
            System.out.println("---");
            //记录新的值（进行除法运算）
            i=i/10;
            System.out.println(i);
            System.out.println("------------");
            //将其进行翻转
            num=num*10+ge;
        }
        //进行打印
        System.out.println(i);
        System.out.println(temp);
        System.out.println(num);
        //进行比较
        System.out.println(num==temp);

    }
}
