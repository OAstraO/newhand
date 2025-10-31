import java.util.Arrays;
import java.util.Scanner;

public class SearchAlgorithm {
    public static void main(String[] args) {
//1、用户交互:使用Scanner对象从控制台读取输入,指导用户输入数据。

        // 创建Scanner对象来读取用户输入
        Scanner scanner = new Scanner(System.in);
        // 打印提示用户输入数组元素数量的信息
        System.out.println("输入数数组数量:");
        // 读取用户输入的数组元素数量
        int n = scanner.nextInt();

//2.数据准备:根据用户输入的元素数量创建一个整型数组。通过循环读取用户输入的数组元素，并将这些元素填充到数组中。

        // 根据用户输入的元素数量，创建一个整型数组
        int[] array = new int[n];
        // 打印提示用户输入数组元素的提示信息
        System.out.println("输入数组元素,用空格隔开:");
        // 循环读取用户输入的每个数组元素，并存储到数组中
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }
//3.查找实现:根据用户选择的查找方法，调用相应的查找函数。
// 顺序查找（线性查找）:代码遍历数组中的每个元素，直到找到匹配的元素或者到达数组的末尾。
//折半查找（二分查找）:首先确保数组是有序的（通过`Arrays.sort()`排序），然后使用二分查找算法在数组中查找目标元素。

        // 打印提示用户输入要查找的元素的提示信息
        System.out.println("输入要查找的元素:");
        // 读取用户输入的查找元素
        int key = scanner.nextInt();

        // 打印提示用户选择查找方法的提示信息
        System.out.println("选择查找方法:");
        // 打印线性查找和二分查找的选项
        System.out.println("1.顺序查找");
        System.out.println("2.折半查找");
        // 读取用户选择的查找方法
        int method = scanner.nextInt();
//4、结果输出
//根据查找结果，输出相应的信息。
//如果找到元素，输出其索引；如果没有找到，输出元素未找到的消息

        // 根据用户选择的查找方法执行查找，并存储结果
        int result;
        switch (method) {
            case 1:
                // 如果用户选择了顺序查找，调用顺序查找方法
                result = linearSearch(array, key);
                break;
            case 2:
                // 如果用户选择了折半查找，首先对数组进行排序，然后调用折半查找方法
                Arrays.sort(array);
                result = binarySearch(array, key);
                break;
            default:
                // 如果用户选择了一个无效的查找方法，打印错误信息，关闭scanner并结束程序
                System.out.println("选择无效");
                scanner.close();
                return;
        }

        // 根据查找结果打印信息
        if (result == -1) {
            // 如果查找失败，打印元素未找到的信息
            System.out.println("元素未找到");
        } else {
            // 如果查找成功，打印元素找到的索引信息
            System.out.println("元素找到的索引为: " + result);
        }
        // 关闭scanner对象
        scanner.close();
    }

//顺序查找:
//从数组的第一个元素开始，逐个比较直到找到匹配的元素或者到达数组的末尾。
//如果找到匹配的元素，返回该元素的索引。
//如果没有找到匹配的元素，返回-1。

    // 顺序查找方法的定义
    public static int linearSearch(int[] arr, int key) {
        // 遍历数组中的每个元素
        for (int i = 0; i < arr.length; i++) {
            // 如果当前元素与查找键相同，返回当前索引
            if (arr[i] == key) {
                return i;
            }
        }
        // 如果没有找到元素，返回-1
        return -1;
    }


//折半查找:
//首先，使用`Arrays.sort()`对数组进行排序，确保数组是有序的。
//通过不断缩小搜索范围，将查找范围分为两半，每次选择中间的元素进行比较。
//如果中间元素与目标值相等，则查找成功。
//如果中间元素大于目标值，则缩小搜索范围到左半部分；如果小于目标值，则缩小到右半部分。
//重复上述过程，直到找到目标值或搜索范围为空。

    // 折半方法的定义
    public static int binarySearch(int[] arr, int key) {
        // 初始化low和high变量，分别代表搜索范围的开始和结束
        int low = 0;
        int high = arr.length - 1;

        // 循环直到low大于high，即搜索范围被完全检查
        while (low <= high) {
            // 计算中间索引
            int mid = (low + high) / 2;

            // 如果中间元素与查找键相同，返回中间索引
            if (arr[mid] == key) {
                return mid;
            }
            // 如果中间元素小于查找键，调整low到中间索引的右侧
            else if (arr[mid] < key) {
                low = mid + 1;
            }
            // 如果中间元素大于查找键，调整high到中间索引的左侧
            else {
                high = mid - 1;
            }
        }
        // 如果没有找到元素，返回-1
        return -1;
    }
}
