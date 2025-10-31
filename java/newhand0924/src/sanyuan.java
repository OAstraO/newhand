public class sanyuan {
    public static void main(String[]args){
        //求两个整数的最大值
        int a=10;
        int b=20;
        //格式：关系表达式？表达式1：表达式2;
        int max=(a>=b)?a:b;
        System.out.println("max"+max);
        //同理
        int min=(a<=b)?a:b;
        System.out.println("min"+min);
        //可知执行流程为：先判断表达式是否成立;成立就执行表达式1，反之执行表达式2

    }


}
