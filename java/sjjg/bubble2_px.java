public class bubble2_px {
    // 改良的冒泡排序
    public static void improvedBubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;
        // 外层循环控制次数
        for (int i = 0; i < n - 1; i++) {
            swapped = false;  // 每次开始时假设没有交换
            // 内层循环进行相邻元素的比较和交换
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // 交换 arr[j] 和 arr[j + 1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;  // 发生了交换
                }
            }
            // 如果在一次内层循环中没有发生任何交换，则数组已经有序，提前结束
            if (!swapped) {
                break;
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

        improvedBubbleSort(arr);

        System.out.println("Sorted array:");
        printArray(arr);
    }
}