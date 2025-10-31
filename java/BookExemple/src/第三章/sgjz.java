package 第三章;
//3.7static关键字
// 3.7.1静态（全局）属性（在java程序中使用static修饰属性）
// 3.7.2静态方法
// 3.7.3静态代码块
public class sgjz {
    public static void main(String[] args) {
        Student5 stu1 = new Student5("张三",19);
        Student5 stu2 = new Student5("李四",20);
        Student5 stu3 = new Student5("王五",18);
        stu1.setAge(20);
        stu2.setName("小明");
        Student5.setSchool("C大学");
        stu1.info();
        stu2.info();
        stu3.info();
        stu1.school="B大学";
        stu1.info();
        stu2.info();
        stu3.info();

    }
}
class Student5{
    {
        System.out.println("我是构造代码块。" );
    }
    static{
        System.out.println("我是静态代码块。" );
    }
    String name;
    int age;
    //String school="A大学";
    static String school="A大学";
    public  Student5(String name,int age){
        this.name=name;
        this.age=age;
        System.out.println("我是student5的构造方法。" );
    }
    public void info(){
        System.out.println("姓名是 " + name + ",年龄是 " + age + "学校是 "+school);
        System.out.println();
        System.out.println("姓名是 " + this.name + ",年龄是 " + this.age + "学校是 "+school);
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age){
            this.age=age;
    }
    public String getSchool(){
        return school;
    }
    public static void setSchool(String school){
        Student5.school=school;
    }
}