

public class bubble3_px  {
    public static void main(String args[]) {
        int i, j, tmp;
        int data[] = {77, 5, 90, 27, 2, 48}; // 原始数据

        System.out.println("传统冒泡排序法：");
        System.out.print("原始数据为：");
        printArray(data);

        for (i = 5; i > 0; i--) { // 扫描次数
            for (j = 0; j < i; j++) { // 比较和交换次数
                // 比较相邻两数，如第一数较大则交换
                if (data[j] > data[j + 1]) {
                    tmp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = tmp;
                }
            }
            // 打印各次扫描后的结果
            System.out.print("第" + (6 - i) + "次排序后的结果是：");
            printArray(data);
        }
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