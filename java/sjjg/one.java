
public class one {
    public static void main(String[] args) {
        // 创建一个整数数组并初始化
        int[] nums = {1, 2, 3, 4, 5};
        // 打印数组中的元素
        System.out.print("数组元素为:");
//        增强型for循环 int number 把遍历到的数赋值给它 :表示从...中 nums为所要遍历的
        for (int number : nums) {
            System.out.print(number);
        }
        // 插入操作：增加一个元素到数组末尾
        nums = insertElement(nums, 6);
        System.out.println();
        System.out.print("插入 6 后的数组元素为:");
        for (int number : nums) {
            System.out.print(number);
        }
        System.out.println();
        // 删除操作：删除一个指定的元素
        nums = deleteElement(nums, 3);
        System.out.print("删除 3 后的数组元素:");
        for (int number : nums) {
            System.out.print(number);
        }
        System.out.println();
    }

    // 插入元素到数组末尾
    public static int[] insertElement(int[] array, int element) {
        int[] newArray = new int[array.length + 1];
//        使用System.arraycopy方法将原数组array的所有元素从索引0开始复制到新数组newArray。
//        array.length 指定了要复制的元素数量，这样所有原数组的元素都被复制到了新数组中。
//        public static void arraycopy(Object src, int srcPos, Object dest, int destPos, int length)
//        src: 原数组（即要复制的数组）。srcPos: 原数组中开始复制的位置（索引）。dest: 目标数组（即要将数据复制到的数组）。
//        destPos: 目标数组中的起始位置（索引），从这里开始填充数据。length: 要复制的元素数量。
        System.arraycopy(array, 0, newArray, 0, array.length);
//        在新数组的最后一个位置插入新元素
        newArray[array.length] = element;
        return newArray;
    }

    // 从数组中删除指定元素
    public static int[] deleteElement(int[] array, int element) {
        int count = 0;
        for (int value : array) {
            if (value == element) {
                count++;
            }
        }
        if (count == 0) {
            return array;
        }
        int[] newArray = new int[array.length - count];
        int index = 0;
        for (int value : array) {
            if (value != element) {
                newArray[index++] = value;
            }
        }
        return newArray;
    }
}