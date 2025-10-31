import java.util.Scanner;
public class a1 {
    public static void main(String[] args) {
        int  s=0 ;
        //查看计算逻辑
        for(int i=0; i<=10;i+=2 ){
            s+=i ;
            System.out.println(i);
            System.out.println(s);}
        System.out.println("最终结果为"+s);
        System.out.println("------------");
        int  a=0 ;
        for ( int i=1;i<=4; i++) {
            if (i%3==0) {continue;}
            a+=i ;
            System.out.println(i);
            System.out.println(a);
        }
        System.out.println("最终结果为"+a);
        System.out.println("------------");
        int i=89;
        char ch1='a';
        char ch2=(char)i;
        System.out.println(ch1+ch2);
        System.out.println("------------");
        char c='\0';
        char c1='\u0000';
        char o=0;
        System.out.println(c);
        System.out.println(c1);
        System.out.println(o);
        System.out.println("------------");
        int b=7;
        int b1=b++;
        System.out.println(b);
        System.out.println(b1);
        System.out.println("-----");
        int b2=9;
        int b3=++b2;
        System.out.println(b2);
        System.out.println(b3);
        System.out.println("------------");
        System.out.printf("%7d",100);
        System.out.println("------------");
        Scanner sc = new Scanner(System.in);
        // 先读取键盘输入的字符串
        System.out.println("input name :");
        String name = sc.nextLine();
        // 后读取键盘输入的int值
        System.out.println("input id :");
        int id = sc.nextInt();
        System.out.println("id = " + id + " name =[" + name+"]" );
        System.out.println("execute finish !");
//若颠倒取值顺序
        System.out.println("------------");
        System.out.println("input id1 :");
        int id1 = sc.nextInt();
        sc.nextLine();
        System.out.println("input name1 :");
        String name1 = sc.nextLine();
        System.out.println("id = " + id1 + " name =[" + name1+"]" );
        //可以先输入数字然后按空格键后再输入字符，但是不可以直接数字和字符连接在一起，会报错
        //或者录入nextInt()的下一行写sc.nextLine();
    }
}
