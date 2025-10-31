public class shuzu02 {
    public static void main(String[]args){
        //定义一个数组，存储1,2,3,4,5,6,7,8,9,10
        int[]arr={1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        int count=0;
        //遍历数组得到每一个元素，统计数组里面一共有多少个能被3整除的数字(取到的模不等于3，)
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
            System.out.println("_____");
            if (arr[i] % 3 ==0) {
                System.out.println(i);
                count++;
            }
        }
        System.out.println("_______________________");
        System.out.println("数组里面一共有"+count+"个能被3整除的数字");
    }
}
