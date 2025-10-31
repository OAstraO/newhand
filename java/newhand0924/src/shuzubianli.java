public class shuzubianli {
    public static void main(String[] args) {
    /*一维数组的定义与遍历
    定义一个数组，将序列{0,1,2,3,4,5)赋值给数组，并访问数据的每一个元素。
    在定义数组时将序列0,1,2,3,4.5?赋值给数组。
     */
        //定义数组
        int[] arr = {0, 1, 2, 3, 4, 5};
        System.out.print("[");
        // 输出数组的元素，可以用 for 循环语句依次输出数组的元素，各元素用“,”间隔可以更清楚的输出元素。
        for (int i = 0; i < arr.length; i++) {
            if(i< (arr.length-1)){
                System.out.print(i+",");
            }
            else{System.out.println(i+"]");
            }
        }
        System.out.print("Press any key to continue...");
        // 在最后一个元素输出时，后面就不需要加“,”了，所以循环到 length-1 时不:打印“,”
    }
}
