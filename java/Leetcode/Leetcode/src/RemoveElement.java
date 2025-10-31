//移除指定元素的暴力解法
import java.util.Arrays;

public class RemoveElement {
    //实参
    public static void main(String[] args) {
        //定义初始数组
        int[] originalArray = {1, 2, 3, 4, 5, 3, 6};
        //定义所要被移除的元素值
        int elementToRemove = 3;
        //定义一个新数组
        int[] newArray = removeElement(originalArray, elementToRemove);
        //输出初始数组和最终数组
        //Arrays.toString()用于将数组转换为字符串表示形式。
        // 调用该方法会返回一个包含数组元素的字符串，数组元素用逗号分隔并以方括号 [ ] 包围。
        /*例子 定义数组，输出数组(一维数组用Arrays.toString(),二位数组用Arrays.deepToString())
        int[] arr1 = {1, 1, 2, 2, 5, 7, 6};
        System.out.println("Original Array: " + Arrays.toString(arr1));
        int[][]arr2={
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        System.out.println("Original Array: " + Arrays.deepToString(arr2));*/

        System.out.println("Original Array: " + Arrays.toString(originalArray));
        System.out.println("Array after removing " + elementToRemove + ": " + Arrays.toString(newArray));
    }
//形参
    public static int[] removeElement(int[] array, int element) {
        // 计算移除元素后的新数组长度
        int count = 0;
        for (int value : array) {
            if (value != element) {
                count++;
            }
        }

        // 创建新数组
        int[] newArray = new int[count];
        int index = 0;

        // 填充新数组
        for (int value : array) {
            if (value != element) {
                newArray[index++] = value;
            }
        }
        //回到新数组
        return newArray;
    }
}