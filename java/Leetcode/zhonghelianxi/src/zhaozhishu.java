//素数=质数
public class zhaozhishu {
    public static void main(String[]args) {
        int geshu=0;//计数要放在外循环
        //100.for i(可以快速键成)
        //内循环在判断i是不是质数
        for (int i = 101; i <= 200; i++) {
            boolean zhishu = true;
            for (int j = 2; j < i; j++) {
                //j表示2~i-1的数
                if (i % j == 0) {
                    //能被整除说明i不是质数
                    zhishu = false;
                    break;
                }
            }
            if (zhishu) {
                System.out.println(i+"是质数");
                geshu++;
            } else {
                System.out.println("不是质数");
            }
        }
        System.out.println("_____________");
        System.out.println(geshu);
    }
}
