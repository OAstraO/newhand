package simple100;
/*给你一个 非严格递增排列 的数组 nums ，
原地 删除重复出现的元素，
使每个元素 只出现一次 ，
返回删除后数组的新长度。
元素的 相对顺序 应该保持 一致 。
然后返回 nums 中唯一元素的个数。*/
public class lc26 {//删除有序数组的重复项
    public void test() {
            int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
            //int[]nums={0,0,1,1,1,2,2,3,3,4};
            //int[]nums={0,1,2,3,4,    2,2,3,3,4};
            System.out.println(removeDuplicates(nums));
    }
    //主要操作
    public  int removeDuplicates(int[] nums) {
        //索引，存储顺序
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[index] != nums[i]) {
                nums[++index] = nums[i];
            }
        }
        return ++index;
    }
}

