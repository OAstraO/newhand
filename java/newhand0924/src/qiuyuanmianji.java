public class qiuyuanmianji {
    //圆(Circle)类，具有两个double属性，即pi(圆周率)和r(圆半径)
   private static double pi=3.14;//圆周率
    private double r;//半径

    public double getR() {
        return r;
    }

    public void setR(double r) {
        this.r = r;
    }
    //求圆的面积
    public double area() {
        double area = pi * r * r;
        return area;
    }
    //显示面积
    public void diaplay() {
        System.out.println("圆的面积为：" + area());
    }
}