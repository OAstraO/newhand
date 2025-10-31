package szz;
import java.util.Scanner;

public class szz1test {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入nums1数组的数据：");
        String str=sc.next().toString();
        String[]arr=str.split(",");//根据匹配给定的正则表达式来拆分字符串
        //通过键盘录入数组
        int[]nums1=new int[arr.length];
        System.out.print("[");
        for(int j=0;j<nums1.length;j++){
            nums1[j]=Integer.parseInt(arr[j]);
            System.out.print(nums1[j]+" ");
        }
        System.out.print("]");
    }
}
