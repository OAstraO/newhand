package 第二章;
//2.6.1方法的定义
// 一段可以重复调用的代码
//2.6.2方法的重载
public class way {
    public static void main(String[] args) {
        //调用打印矩形的方法
        printRectangle(3, 5);
        printRectangle(2, 4);
        printRectangle(6, 10);
        System.out.println("________________________");
        //调用打印矩形面积的方法
        int area=getArea(3,5);
        System.out.println("The area is "+area);
        System.out.println("________________________");
        //调用方法的重载
        int sum1=add(4,5);
        int sum2=add(4,5,6);
        double sum3=add(4.1,5.2);
        System.out.println("sum1 is "+sum1);
        System.out.println("sum2 is "+sum2);
        System.out.println("sum3 is "+sum3);
    }
    //定义一个打印矩形的方法
    public static void printRectangle(int height, int width) {
        for (int i=0;i<height;i++) {
            for (int j=0;j<width;j++) {
                System.out.print("*");
            }
            System.out.print("\n");
        }
        System.out.print("\n");
    }
    //定义一个打印矩形面积的方法
    public static int getArea(int x,int y){
        int temp=x*y;
        return temp;
    }

    //2.6.2方法的重载

    //定义一个方法实现两个整数相加
    public static int add(int o,int p){
        return o+p;
    }
    //定义一个方法实现三个整数相加
    public static int add(int o,int p,int q){
        return o+p+q;
    }
    //定义一个方法实现两个小数相加
    public static double add(double o,double p){
        return o+p;
    }
}