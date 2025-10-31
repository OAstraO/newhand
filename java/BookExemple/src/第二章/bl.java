package 第二章;
//2.2.1变量的定义
//应用程序将程序运行期间产生的临时数据保存在内存单元中，每个内存单元都用一个标识符来标识(标识符=变量，数据=变量的值)

//2.2.2变量的数据类型P29
// 基本数据类型（整数型byte,short,int,long、浮点型float,double、字符型char、布尔型boolean）
//引用数据类型（类class、接口interface、数组、枚举enum、注解annotation）

//2.2.3变量的类型转换（自动/强制）
public class bl {
    public static void main(String[] args) {
        //自动转换
        byte b=9;
        int c=b;
        System.out.println(c);
        //强制转换
        int a=100;
        byte d=(byte)a;
        System.out.println(d);
        //表达式类型自动提升
        byte b1=2;
        byte b2=4;
        //报错 byte b3=b1+b2;
        byte b3=(byte)(b1+b2);
        System.out.println(b3);
    }
}
//2.2.4变量的作用域（变量的作用范围内）