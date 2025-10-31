package 第五章;

public class mathdemo1 {
    public static void main(String[] args) {
        System.out.println("计算-10的绝对值: "+Math.abs(-10));           //10
        System.out.println("求>5.6的最小整数: "+Math.ceil(5.6));         //6.0
        System.out.println("求<-4.2的最大整数: "+Math.floor(-4.2));      //-5.0
        System.out.println("对-4.6进行四舍五入: "+Math.round(-4.6));     //-5
        System.out.println("求2.1和-2.1中的较大值: "+Math.max(2.1,-2.1));//2.1
        System.out.println("求2.1和-2.1中的较小值: "+Math.min(2.1,-2.1));//-2.1
        System.out.println("生成1个>0.0&&<1.0的随机数: "+Math.random()); //随机
        System.out.println("计算4的开平方的结果: "+Math.sqrt(4));        //2.0
        System.out.println("计算指数函数2的3次方的值: "+Math.pow(2,3));   //8.0


    }
}
