public class shuzu01 {
    public static void main(String[]args){
        //定义数组
        int[]arr={2,4,6,8,2,4,0,3,5,7,9};
        //利用for循环实现遍历数组，并求和
        int sum=0;
        for(int i=0;i< arr.length;i++){
            System.out.println(arr[i]);
            sum=sum+arr[i];
        }
        System.out.println("------------------");
        System.out.println("该数组的所有数据之和为："+sum);
    }
}
