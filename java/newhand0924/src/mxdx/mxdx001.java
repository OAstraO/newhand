package mxdx;
public class mxdx001 {
    public mxdx001() {
    }
//带参构造

    //成员变量
    private String name;
    private int age;

    //设置姓名
    public void setName(String name) {
        this.name = name;
    }

    //获取姓名
    public String getName() {
        return name;
    }

    //获取年龄
    public int getAge() {
        return age;
    }

    //设置年龄
    public void setAge() {
        this.age = age;
    }

   /* public class mxdx {//实参
        public static void main(String[] args) {
            student s1 = new student();
            s1.setName("寸");
            s1.setAge(11);
            System.out.println(s1.setName());
        }
    }*/
}
