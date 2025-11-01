package 第四章;
//4.5Object类

public class ol {
    public static void main(String[] args) {
        Animal7 animal=new Animal7();
        System.out.println(animal.toString());
    }
}
class Animal7{
    //定义动物叫的方法
    void shout(){
        System.out.println("动物叫！！");
    }
}