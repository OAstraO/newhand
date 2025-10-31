public class bubble_px {
    // 传统的冒泡排序
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        // 外层循环控制次数
        for (int i = 0; i < n - 1; i++) {
            // 内层循环进行相邻元素的比较和交换
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // 交换 arr[j]和 arr[j + 1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
            // 打印每次排序后的结果
            System.out.println("After pass " + (i + 1) + ": ");
            printArray(arr);
        }
    }

    // 用于打印数组
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Unsorted array:");
        printArray(arr);

        bubbleSort(arr);

        System.out.println("Sorted array:");
        printArray(arr);
    }
}