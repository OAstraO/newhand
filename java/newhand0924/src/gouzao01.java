public class gouzao01 {
    public static void main(String[] args) {
        System.out.println("声明对象...");//声明对象
        demo d=null;//实例化对象
        System.out.println("实例化对象...");
        d=new demo("xxx",11);
        demo dd=new demo("nn",1);
        dd.read();

    }
    //定义实参
}
//定义行参
//定义一个类
class demo {
    private String name;//名字
    private int quantity;//数量
public demo(){
    System.out.println("这是一个无参构造");
}
    public demo(String name,int quantity){
        System.out.println("这是一个含2个参数的构造方法，初始化语句为"+name+","+quantity);
    }
    public void read(){
    System.out.println("它的名字是"+name+"它的数量有"+quantity);
    }
    public String getName() {//获取名字
        return name;
    }
    public void setName(String name){//设置名字
        this.name=name;
}
   public int getQuantity(){
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

}

