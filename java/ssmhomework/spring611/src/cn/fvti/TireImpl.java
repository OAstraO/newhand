package cn.fvti;
public class TireImpl implements Tire {
    //定义轮胎半径(定义的属性一般是私有的)
    private int radius;
//    注入轮胎半径值
    public void setRadius(int radius) {
        this.radius = radius;
    }
    @Override
    public void roll() {
        System.out.println("2."+radius+"寸轮胎滚动了");
    }
}

