//导包
import java.util.Scanner;
//二分查找
//测试——实参
public class sz704 {
    public static void main(String[]arges){
    //采用左闭右闭写法
        int[] num={-1,0,3,5,9,12};
        //键入目标数据
        Scanner sc=new Scanner(System.in);
        System.out.println("请录入要查找的数据：");
        int target =sc.nextInt();
        //赋值给形参
        int r=erfenb(num,target);
        if(r!=-1){
            System.out.println("元素"+target+"的位置"+r);
        }else {
            System.out.println("不存在");
        }

    }

    //形参,定义所要用到的4个值
    public static int erfenb(int[]nums, int target) {
        if(target<nums[0]||target>nums[nums.length-1]){
            return -1;
        }//避免溢出
        //定义最左边的值和最右边的值(左闭右闭)
        int left = 0;
        int right = nums.length - 1;//索引值=数组长度-1
        //写二分法公式
        while (left <= right) {
            int middle = left + ((right - left) >>1);
        //进行对比
        if (nums[middle]>target){
//移动右边
            right=middle-1;
        } else if (nums[middle]<target) {
//移动左边
            left=middle+1;
        }
        else {
            return middle;
        }
        }
        return -1;
    }
    //左闭右开
    public static int eff(int[]nums,int target){
        int left=0;
        int right=nums.length;
        while(left<right){
            int mid=left+((right-left)/2);
            if(nums[mid]<target){
            //左边移动
                left=mid+1;
            } else if (nums[mid]>target) {
                //右边移动
                right=mid;
            }
            else{
                System.out.println();
            }
        }
        return -1;
    }
}
//总结
// 1.数组是怎么定义的
// 2.二分法的逻辑是什么，要采用左闭右闭还是左闭右开。
// 3.最大值为其索引值=其长度-1
// 4.先确定前提条件后再做判断
//大于小于号的应用
/*格式
public static int 自定义名(int[]nums,int target){
    定义左右边界数据
    int left=0;
    int right=nums.length;

    判断条件
    while(left<right){
        int mid=left+((right-left)>>1);
        if(nums[mid]<target){
            //左边界移动
            left=mid+1;
        } else if (nums[mid]>target) {
            //右边界移动
            right=mid;
        }
        else{
            System.out.println();
        }
    }
    return -1;
}*/
