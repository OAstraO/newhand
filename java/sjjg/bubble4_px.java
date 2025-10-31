public class bubble4_px {
    public static void main(String[] args) {
        int i, j, tmp;
        int data[] = {6, 52, 77, 5, 90, 27, 2, 48}; // 原始数据

        System.out.println("改良的冒泡排序法：");
        System.out.print("原始数据为：");
        printArray(data);

        int n = data.length; // 获取数组长度
        for (i = n - 1; i > 0; i--) { // 扫描次数
            boolean swapped = false; // 记录交换状态

            // 比较和交换次数
            for (j = 0; j < i; j++) {
                // 比较相邻两数，如第一数较大则交换
                if (data[j] > data[j + 1]) {
                    tmp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = tmp;
                    swapped = true; // 标记发生了交换
                }
            }

            // 打印各次扫描后的结果
            System.out.print("第" + (n - i) + "次排序后的结果是：");
            printArray(data);

            // 如果没有交换发生则说明数组已经有序，提前结束
            if (!swapped) {
                System.out.println("提前结束排序，数组已排序。");
                break;
            }
        }

        // 打印最终的排序结果
        System.out.print("排序后结果为：");
        printArray(data);
    }

    // 用于打印数组
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.print("\n");
    }
}