import java.util.Arrays;
import java.util.Scanner;

public class InsertionSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 输入数组元素数量
        System.out.print("请输入元素的个数：");
        int n = scanner.nextInt();

        // 创建数组
        int[] array = new int[n];

        // 读取数组元素
        for (int i = 0; i < n; i++) {
            System.out.print("请输入第" + (i + 1) + "个元素：");
            array[i] = scanner.nextInt();
        }

        // 打印原始数组
        System.out.println("您输入的原始数组是：" + Arrays.toString(array));

        // 进行插入排序
        insertionSort(array);

        // 打印排序后的数组
        System.out.println("排序后的数组是：" + Arrays.toString(array));
    }

    private static void insertionSort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;

            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
            //打印每轮排序后的数组
            System.out.println("第"+i+"轮排序后的数组"+Arrays.toString(array));
        }
    }
}