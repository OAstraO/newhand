import java.util.Arrays;
//移除元素
//测试——实参
public class sz27 {
    public static void main(String[]args){
        int[]nums={1,5,7,3,2,2,3};
        int val=3;
        //移除指定元素返回新长度
        int newlength=removeElement(nums, val);
        //根据新长度创建新数组
        int[]newnums=Arrays.copyOf(nums,newlength);
        //打印新旧数组元素
        System.out.println("nums:"+Arrays.toString(nums));
        System.out.println("newnums:"+Arrays.toString(newnums));

    }
    //快慢指针 都从头开始，先把第一个数分别赋值给快慢指针，
    // 快指针进行遍历去寻找对应的所要替换的值，
    // 慢指针负责记录位置等待快指针将无需替换的值往前传递

    public static int km(int[]nums,int val){
       int m=0;
       for(int k=0;k< nums.length;k++){
           //进行判断
           if(nums[k]!=val){
               nums[m]=nums[k];
               m++;
           }else {
               continue;
           }
       }
        return m;
    }
    //相向双指针法一，分别给左边和右边的指针赋值(左闭右闭区间)，将right移到从右数第一个值不为val的位置，
    // left位置的元素需要移除
    //将right位置的元素移到left（覆盖），right位置移除
    class Solution {
        public int removeElement(int[] nums, int val) {
            int left = 0;
            int right = nums.length - 1;
            while(right >= 0 && nums[right] == val) right--; //将right移到从右数第一个值不为val的位置
            while(left <= right) {
                if(nums[left] == val) { //left位置的元素需要移除
                    //将right位置的元素移到left（覆盖），right位置移除
                    nums[left] = nums[right];
                    right--;
                }
                left++;
                while(right >= 0 && nums[right] == val) right--;
            }
            return left;
        }
    }

    //相向双指针法二，左指针去找与val值相等的数，再把右指针的数赋值给左指针(覆盖)
    class Solution1 {
        public int removeElement(int[] nums, int val) {
            int left = 0;
            int right = nums.length - 1;
            while(left <= right){
                if(nums[left] == val){
                    nums[left] = nums[right];
                    right--;
                }else {
                    // 这里兼容了right指针指向的值与val相等的情况
                    left++;
                }
            }
            return left;
        }
    }
    private static  int removeElement(int[] nums, int val) {
        int l = 0, r = nums.length - 1;
        while (l <= r) {
            while (l <= r && nums[l] != val) {
                l++;
            }

            while (l <= r &&  nums[r] == val) {
                r--;
            }

            if (l <= r) {
                int temp = nums[l];
                nums[l++] = nums[r];
                nums[r--] = temp;
            }
        }

        return l;
    }
    /* 定义2个指针
    l = 0，r = length-1
     while循环 l <= r
     l 从左向右找等于 val 的, while(l <= r && nums[l] != val) l++
     r 从右向左找不等于 val 的, while(l <=r && num[r] == val) r++
     如果 l、r 跳出循环了，此时 l<= r, 则把r的值给l，l++, r-- 继续 while 循环
     最后返回l*/

}
