package 第五章;
//5.1字符串类
// 5.1.1String类的初始化
// 5.1.2String类的常见操作(获取,转换,替换,去除空格,判断,截取,分割)
// 5.1.3StringBuffer类
// 5.1.4StringBuilder类

public class zf {
    public static void main(String[] args) throws Exception{
        // 5.1.1String类的初始化

        //创建一个 空 的字符串
        String str1 =new String();

        //创建一个内容为 abcd 的字符串
        String str2=new String("abcd");

        //创建一个内容为 字符数组 的字符串
       char[]charArry=new char[]{'G','E','F'};
        String str3=new String(charArry);

        //创建一个内容为 字节数组 的字符串
        byte[]arr={97,98,99};
        String str4=new String(arr);

        System.out.println("a"+str1+"b");
        System.out.println(str2);
        System.out.println(str3);
        System.out.println(str4);
        System.out.println("------------------------");
        // 5.1.2String类的常见操作

        //1.字符串的获取
        // 定义字符串
        String zoo="欢迎大家逛动物园，我们这里的动物园是最大的动物园";
        System.out.println("这句话的字数是："+zoo.length());
        System.out.println("这句话的第一个字是："+zoo.charAt(0));
        System.out.println("动第一次出现的位置是："+zoo.indexOf('动'));
        System.out.println("动最后一次出现的位置是："+zoo.lastIndexOf('动'));
        System.out.println("动物园第一次出现的位置是："+zoo.indexOf("物园"));
        System.out.println("动物园最后一次出现的位置是："+zoo.lastIndexOf("动物园"));
        System.out.println("-------------");

        //2.字符串的转换操作
        String str5="abcd";
        System.out.println("将字符串转换为字符数组后的结果为：");
        char[]charArry1=str5.toCharArray();//字符串→字符数组
        for(int i=0;i<charArry1.length;i++){
            if(i!=charArry1.length-1){
                //不是最后一位就加,
                System.out.print(charArry1[i]+",");
            }else {
                //是最后一位不加,
                System.out.print(charArry1[i]);
            }
        }
        System.out.println("将int值转换为String类型之后的结果："+String.valueOf(12));
        System.out.println("将字符串转换为大写字母之后的结果："+str5.toUpperCase());
        System.out.println("将字符串转换为小写字母之后的结果："+str5.toLowerCase());
        System.out.println("-------------");

        //3.字符串的替换和去除空格操作
        String s="itcast";
        System.out.println("将it替换为cn.it之后的结果："+s.replace("it","cn.it"));
        String s1="        i t c a s t       ";
        System.out.println("去除字符串两端空格后的结果："+s1.trim());
        System.out.println("去除字符串所有空格后的结果："+s1.replace(" ",""));
        System.out.println("-------------");

        //4.字符串的判断操作
        String a1="String";
        String a2="Str";
        String a3=new String("charArry");
        String a4=new String("charArry");
        System.out.println("判断是否以Str开头："+a1.startsWith("Str"));
        System.out.println("判断是否以ng结尾："+a1.endsWith("ng"));
        System.out.println("判断是否包含tri："+a1.contains("tri"));
        System.out.println("判断字符串是否为空："+a1.isEmpty());
        System.out.println("判断a1和a2两个字符串是否相等："+a1.equals(a2));
        System.out.println("判断a3和a4两个字符串是否相等："+a3.equals(a4));
        System.out.println("判断a3和a4两个字符串的地址是否相等："+(a3==a4));
        System.out.println("-------------");

        //5.字符串的截取和分割
        String a="石家庄-武汉-哈尔滨";
        System.out.println("从第5个字符截取到末尾："+a.substring(4));
        System.out.println("从第5个字符截取到第6个："+a.substring(4,6));
        System.out.println("分割后字符串数组中的元素依次为：");
        String[]strArry=a.split("-");//字符串→字符串数组
        for(int i=0;i<strArry.length;i++){
            if(i!=strArry.length-1){
                //不是最后一位就加,
                System.out.print(strArry[i]+",");
            }else {
                //是最后一位不加,
                System.out.print(strArry[i]);
            }
        }
        System.out.println("");
        System.out.println("------------------------");


    }
    // 5.1.3StringBuffer类
    public static void add(){

    }
}
