//导包——Java中Arrays类的常用方法
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
//数组排序
public class larrys {
    public static void main(String[] args) {
        //Arrays.fill(); //填充数组(下面为例子)
        int[] arr = new int[5];//新建一个大小为5的数组
        Arrays.fill(arr, 4);//给所有值赋值4
        String str = Arrays.toString(arr); // Arrays类的toString()方法能将数组中的内容全部打印出来
        System.out.println(str);//输出：[4, 4, 4, 4, 4]
        System.out.println("-------------------");
        System.out.println();
        int[] arrr = new int[5];//新建一个大小为5的数组
        Arrays.fill(arr, 2,4,6);//给第2位（0开始）到第4位（不包括）赋值6
        String sttr = Arrays.toString(arrr); // Arrays类的toString()方法能将数组中的内容全部打印出来
        System.out.println(sttr);//输出：[0, 0, 6, 6, 0]
        System.out.println("-------------------");
        System.out.println();
        //Arrays.sort(); //数组排序
        //数字排序
        int[] intA = new int[] { 4, 1, 3, -23 };
        Arrays.sort(intA);
        System.out.println(Arrays.toString(intA));//输出： [-23, 1, 3, 4]
        System.out.println("-------------------");
        System.out.println();
        //字符串排序，先大写后小写
        String[] strray = new String[] {"z","a","C"};
        Arrays.sort(strray);
        System.out.println(Arrays.toString(strray));//输出： [C, a, z];Arrays.toString(); //将数组中的内容全部打印出来
        System.out.println("-------------------");
        System.out.println();
        //严格按字母表顺序排序，也就是忽略大小写排序 Case-insensitive sort
        Arrays.sort(strray, String.CASE_INSENSITIVE_ORDER);
        System.out.println(Arrays.toString(strray));//输出： [a, C, z]
        System.out.println("-------------------");
        System.out.println();
       /* //反向排序， Reverse-order sort
        Collections.reverse();
        Arrays.sort(strray, Collections.reverseOrder());
        System.out.println(Arrays.toString(strray));//输出：[z, a, C]
        //忽略大小写反向排序 Case-insensitive reverse-order sort
        Arrays.sort(strray, String.CASE_INSENSITIVE_ORDER);
        Collections.reverse(Arrays.asList(strray));
        System.out.println(Arrays.toString(strray));//输出： [z, C, a]*/




    }
}
