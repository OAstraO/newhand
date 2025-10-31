package npy;

class npy {
    //定义属性
     private String name;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age){
        if(age>=18&&age<=25) {
            this.age = age;
        }else{
            System.out.println("不符合要求");
        }
    }
    public int getAge(){
        return age;
    }

    //定义方法
    public void speak(){
        System.out.println("npy在说话");
    }
    public void sleep(){
        System.out.println("npy在睡觉");
    }
}
public class npy1{
    public static void main(String[] args) {
        npy n=new npy();
        n.setAge(18);
        n.setName("nihao");
        System.out.println(n.getAge());
        System.out.println(n.getName());
        n.speak();
        n.sleep();
    }
}
