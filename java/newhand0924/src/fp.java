//现在有 java程序开发部门,c#程序开发部门,asp.net程序测试部门,前端程序开发部门  4个
//实现员工分配，要求用户输入的员工姓名与应聘语言确定员工应该分配到哪个部门，若公司没有与之匹配的部门请输出提示
import java.util.Scanner;
public class fp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入你的名字：");
        String Name=sc.next();
        System.out.println("请输入你所要应聘的语言：");
        String bm=sc.next();
        switch(bm){
            case "java":
                System.out.println("员工"+Name+"被分配到了java程序开发部门");
                break;
            case "c#":
                System.out.println("员工"+Name+"被分配到了c#程序开发部门");
                break;
            case "asp.net":
                System.out.println("员工"+Name+"被分配到了asp.net程序测试部门");
                break;
            case "前端":
                System.out.println("员工"+Name+"被分配到了前端程序开发部门");
                break;
            default:
                System.out.println("公司没有与之匹配的部门...");
        }

    }
}
