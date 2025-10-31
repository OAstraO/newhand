import java.util.Arrays;

//冒泡排序、快速排序
/*public class szpx {
    public static void main(String[] args) {
        int[]nums={-4,9,20,0,-10,-4,50,2};
        int[]newnums={};
        System.out.println("newnums:"+ Arrays.toString(newnums));
    }
}*/
import java.util.Arrays;

public class szpx {
    public static void main(String[] args) {
        int[] array = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("原始数组: " + Arrays.toString(array));

        // bubbleSort(array);//调用 bubbleSort 方法的语句，目的是对传入的 array 数组进行排序
        quickSort(array, 0, array.length - 1);//调用 quickSort 方法的语句，目的是对传入的 array 数组进行排序
        System.out.println("排序后的数组: " + Arrays.toString(array));
    }
//冒泡排序
    /*public static void bubbleSort(int[] array) {
        //确定数组长度
        int n = array.length;
        //判断是否交换
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    // 交换
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            // 如果没有交换，数组已经有序
            if (!swapped) break;
        }
    }*/
        //快速排序
        public static void quickSort(int[] array, int low, int high) {
            if (low < high) {
                int pi = partition(array, low, high);
                // 递归排序左右部分
                quickSort(array, low, pi - 1);
                quickSort(array, pi + 1, high);
            }
        }

        public static int partition(int[] array, int low, int high) {
            int pivot = array[high]; // 选择最后一个元素作为基准
            int i = (low - 1); // 小于基准的元素的索引
            for (int j = low; j < high; j++) {
                if (array[j] < pivot) {
                    i++;
                    // 交换
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
            // 将基准元素放到正确位置
            int temp = array[i + 1];
            array[i + 1] = array[high];
            array[high] = temp;

            return i + 1; // 返回基准的索引
        }

}