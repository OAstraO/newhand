public class DoWhileDemo {
    public static void main(String[] args) {
        int i = 1;
        // 打印从1到5的数字
        do {
            System.out.println(i);
            i++;
        } while (i <=5);
        System.out.println("__________________");
        //用do...while循环模拟：学完一知识，至少要练习1次
        //定义int型变量count，即练习的次数，初始化值为1
        int count=1;
        //定义boolean型变量isOK，作为一个标记，表示是否学会，初始化值为false
        boolean isOK=false;
        do{//输出正在练习的次数
            System.out.println("正在进行第"+count+"次练习");
            //判断练习次数不少于3时，表示已学会
            if(count>=3){
                isOK=true;
            }//每练习1次，次数自增1
            count++;
        }while(!isOK);//是否学会
        System.out.println("__________________");

    }
}

