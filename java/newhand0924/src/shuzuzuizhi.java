public class shuzuzuizhi {
    public static void main(String[] args) {
        //获取数组的最大值与最小值，定义一个数组，并获取该数组中值最大与最小的元素。
    /* 定义一个一维或二维数组。
    2) 定义临时变量 max、min，用于记住数组的最人、最小值。以获取一维数组最小值为例: 可首先假设数组中第一个元素 arr[0]为最小值，然后使用 for 循环对数组进行遍历，在遍历的过程中只要遇到比 min 值还小的元素，就将该元素赋值给 min。这样一来，变量 min 就能够在循环结束时记住数组中的最小值。
     */
//假设一维数组值为(8,14,25,13,29,-5, 85}，max=85，min=-5
        //定义数组
        int[]arr={8,14,25,13,29,-5, 85};
        //定义临时变量 max、min，
        int max=arr[0];
        int min=arr[0];
        for(int i=0;i< arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
            if (arr[i]>max) {
                max=arr[i];
            }
        }
        System.out.println("min:"+min);
        System.out.println("max:"+max);
    }
}
