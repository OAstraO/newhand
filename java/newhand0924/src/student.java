public class student {
    public static void main(String[] args) {
        students s1=new students();
        s1.name="xx";
        s1.age=19;
        s1.sex="l";
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.sex);
        s1.read("ssss");
        s1.run();
        students s2=s1;
        s2.read("ccc");
        s2.run();
    }
}
//定义一个类
class students{
    //成员变量
    String name;
    int age;
    String sex;
    //方法
    void read(String name){
        int age=9;
        System.out.println("hello!"+name+" wzks");
        System.out.println("hello!I`m"+age+"I`m running now");
    }
    void run(){
        int age=111;
    System.out.println("hello!I`m "+age+" I`m running");
    }
}
