//随便写的
public class leixing {
    //用一下main方法
    public static void main(String[] args) {
        //byte类型的变量
        byte b=10;
        System.out.println(b);
        //short类型的变量
        short s=20;
        System.out.println(s);
        //int类型的变量
        int i=30;
        System.out.println(i);
        //long类型的变量
        long l=10000000000L;
        System.out.println(l);
        //float类型的变量
        float f=10.3F;
        System.out.println(f);
        //double 类型的变量
        double d=10.2;
        System.out.println(d);
        //char类型的变量
        char c='a';
        System.out.println(c);
        //boolean类型的变量
        boolean b1=true;
        boolean b2=false;
        System.out.println(b1);
        System.out.println(b2);
        //int类型的变量
        int a=10;
        System.out.println(a);
        //定义一个int类型的数据和一个byte类型的数据
        int aa=10;
        byte bb=20;
        System.out.println(aa+bb);
        int cc=aa+bb;
        System.out.println(cc);
        //强制类型转化(高→低)
        byte dd=(byte)(aa+bb);
        System.out.println(dd);
        //字符的加法运算
        //定义两个变量，int，char
        int aaa=10;
        char ch='a';
        System.out.println(aaa+ch);
    }
}