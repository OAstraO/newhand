package five_api;

public class Example01 {
    public static void main(String[] args) throws Exception{
        //创建一个空的字符串
        String str1=new String();
        //创建一个内容为abcd的字符串
        String str2=new String("abcd");
        //创建一个内容为 字符数组 的字符串
        char[]charArry=new char[]{'E','F','G'};
        String str3=new String(charArry);
        //创建一个内容为字节数组的字符串
        byte[]arr={97,98,99};
        String str4=new String(arr);
        System.out.println("a"+str1+"b");
        System.out.println(str2);
        System.out.println(str3);
        System.out.println(str4);
    }
}
