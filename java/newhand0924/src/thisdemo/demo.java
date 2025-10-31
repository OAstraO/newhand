package thisdemo;
//定义一个类，用来演示this关键字
public class demo {
    //成员变量
    private int quantity=20;
    //设置数量
    public void setQuantity(int a){
        quantity=a;
    }
    //获取数量
    public int getQuantity(){
        return quantity;
    }
    public void show(){
        //局部变量
        int quantity=10;
        System.out.println(quantity);//输出局部变量
        System.out.println(this.quantity);//输出成员变量
    }
}
