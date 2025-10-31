package five_api;
import java.math.BigInteger;
import  java.util.Random;
public class bigintegerdemo1 {
    public static void main(String[] args) {
        /*public BigInteger(int num,Random rnd) 获取随机大整数，范围[0~2的num次方-1]
          public BigInteger(String val)
          public BigInteger(String val,int radix)
          public static BigInyeger valueOf(long val)静态方法获取BigInteger的对象，
          内部有优化细节：
          对象一旦创建，里面的数据就不能发生改变。*/
        //1.获取一个随机的大整数
        Random r=new Random();
       // BigInteger bd1=new BigInteger(4,r);
        //System.out.println(bd1);//0~14
        for (int i = 0; i < 100; i++) {
            BigInteger bd1=new BigInteger(4,r);
            System.out.println(bd1);//0~14
        }
        System.out.println("-----------------------");
        //获取一个指定的大整数
        
    }
}
