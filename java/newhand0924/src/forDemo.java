public class forDemo {
    public static void main(String[] args) {
        /*for(初始化语句;判断条件语句；控制条件语句){
           循环体
        }*/
        for(int i=1;i<=5;i++){
        System.out.println(i);//打印1-5
        }
        System.out.println("____________________");
        //计算1~5之间所有数据之和
        int sum=0; //分析出要求的究竟是哪个如何去定义变量
        for (int p=1;p<=5;p++){
            sum+=p;
        }
        System.out.println(sum);
        System.out.println("____________________");
        //求1-100之间偶数和
        int he=0;
        for(int q=1;q<=100;q++){
            if (q%2==0){
                he+=q;
            }
        }
        System.out.println("he:"+he);
        System.out.println("____________________");
       //输出所有的水仙花数
        //w水仙花数是一个三位数
        for(int w=100;w<1000;w++){
            //获取到这个数的个十百分别是什么
            int ge=w%10;
            int shi=w/10%10;
            int bai=w/10/10%10;
            if(ge*ge*ge+shi*shi*shi+bai*bai*bai==w){
                System.out.println(w);
            }
        }
        System.out.println("____________________");
        //统计所有水仙花的个数
        //w水仙花数是一个三位数
        int count=0;
        for(int w=100;w<1000;w++){
            int ge=w%10;
            int shi=w/10%10;
            int bai=w/10/10%10;
            if(ge*ge*ge+shi*shi*shi+bai*bai*bai==w){
                count++;//水仙花数+1、其他形式：++count  or count=count+1
            }
        }
        System.out.println("水仙花的个数是："+count);
    }
}
