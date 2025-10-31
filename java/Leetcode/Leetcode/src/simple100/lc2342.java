package simple100;

import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;//适用于需要快速查找键值对的场景。
public class lc2342 {
    /*题目：给你一个下标从0开始的数组 nums，数组中的元素都是正整数。
    请你选出两个下标i和j(i!= j)，且nums[] 的数位和与nums[j] 的数位和相等
    请你找出所有满足条件的下标i和j，
    找出并返回 nums[i] + nums[j] 可以得到的最大值。*/
    public int maximumSum(int[] nums) {
        //创建一个HashMap
        //HashMap<Integer,ArrayList<Integer>> map=new HashMap<>();
        Arrays.sort(nums);
        int max1=-1;
        Map<Integer,Integer> map=new HashMap();
        //用for循环进行枚举
        for(int i=0;i<nums.length;i++){
            int val=get(nums[i]);
            if(!map.containsKey(val)){
                map.put(val,nums[i]);
            }else{
                max1=Math.max(map.get(val)+nums[i],max1);
                map.put(val,nums[i]);
            }
        }
        return max1;
    }

    public int get(int num){
        int s=0;
        while(num>0){
            s=s+num%10;
            num=num/10;
        }
        return s;
    }
}






/*class Solution {
    public int maximumSum(int[] nums) {
        Arrays.sort(nums);
        int ans = -1, n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = n - 1; i >= 0; i--) {
            int sum = 0;
            for (int x = nums[i]; x > 0; x /= 10)
                sum += x % 10;
            if (map.containsKey(sum))
                ans = Math.max(ans, map.get(sum) + nums[i]);
            else map.put(sum, nums[i]);
        }
        return ans;
    }







}*/
    /*class Solution {
    public int maximumSum(int[] nums) {
        HashMap<Integer,ArrayList<Integer>> map=new HashMap<>();
        for(int v:nums){
            int res=sumDigit(v);
            if(!map.containsKey(res)){
                ArrayList<Integer> ans=new ArrayList<>();
                ans.add(v);
                map.put(res,ans);
            }else{
                map.get(res).add(v);
            }
        }
        int max=-1;
        for(Map.Entry<Integer,ArrayList<Integer>> entry:map.entrySet()){
            int key=entry.getKey();
            ArrayList<Integer> value=entry.getValue();
            if(value.size()<=1) continue;
            Collections.sort(value);
            max=Math.max(max,value.get(value.size()-1)+value.get(value.size()-2));
        }
        return max;
    }

    public int sumDigit(int num){
        int sum=0;
        while(num!=0){
            sum+=num%10;
            num/=10;
        }
        return sum;
    }
}









*/
/*直接通过模拟即可
设计一个HashMap数据结构，
key为数位之和num，
value为数位之和为num的每一个数字，因为是有多个的，此处通过ArrayList来存储即可。
class Solution {
    public int maximumSum(int[] nums) {
    //创建一个HashMap
        HashMap<Integer,ArrayList<Integer>> map=new HashMap<>();
        //用for循环
        for(int v:nums){
            int res=sumDigit(v);
            if(!map.containsKey(res)){
                ArrayList<Integer> ans=new ArrayList<>();
                ans.add(v);
                map.put(res,ans);
            }else{
                map.get(res).add(v);
            }
        }
        int max=-1;
        for(Map.Entry<Integer,ArrayList<Integer>> entry:map.entrySet()){
            int key=entry.getKey();
            ArrayList<Integer> value=entry.getValue();
            if(value.size()<=1) continue;
            Collections.sort(value);
            max=Math.max(max,value.get(value.size()-1)+value.get(value.size()-2));
        }
        return max;
    }

    public int sumDigit(int num){
        int sum=0;
        while(num!=0){
            sum+=num%10;
            num/=10;
        }
        return sum;
    }
}*/


   // 枚举右(后执行)，维护左(先判断是否满足)。

/*class Solution {
    public int maximumSum(int[] nums) {
        int n=nums.length;
        Map<Integer,Integer> map=new HashMap<>();

        int ans=-1;

        for(int i=0;i<n;i++){
            int t=nums[i];
            int sum=0;

            while(t!=0){
                sum+=t % 10;
                t/=10;
            }

            if(map.containsKey(sum)){
                int y=map.get(sum);
                ans=Math.max(ans,y+nums[i]);

                if(y<nums[i]){
                    map.put(sum,nums[i]);
                }

            }

            else{
                map.put(sum,nums[i]);
            }

        }

        return ans;
    }
}
*/
