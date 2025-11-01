package 第五章;
import  java.util.Random;
public class randome1 {
    public static void main(String[] args) {
        Random r=new Random();//不传入种子
        //随机生成10个[0,100)之间的整数
        for (int i = 0; i <10 ; i++) {
            System.out.println(r.nextInt(100));}
        System.out.println("--------------");
            Random r1=new Random(13);//创建对象时传入种子
            //随机生成10个[0,100)之间的整数
        for (int x = 0; x <10 ; x++) {
            System.out.println(r1.nextInt(100));
        }
        System.out.println("--------------");
        System.out.println("产生float类型的随机数："+r.nextFloat());
        System.out.println("产生double类型的随机数："+r.nextDouble());
        System.out.println("产生int类型的随机数："+r.nextInt());
        System.out.println("产生0~50之间int类型的随机数："+r.nextInt(50));
    }
}
