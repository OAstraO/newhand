package 第二章;
//2.7.1数组的定义
//声明数组
//数据类型[]数组名=null;
/*数据类型[]数组名;
数组名=new 数据类型[长度]*/
//2.7.2数组的常见操作
//2.7.3二维数组

public class sz {
    public static void main(String[] args) {
        //2.7.1数组的定义
        //声明数组
        //数据类型[]数组名=null;
            /*数据类型[]数组名;
            数组名=new 数据类型[长度]*/
        int[] arr;
        arr = new int[3];
        arr[1] = 10;
        arr[2] = 44;
        System.out.println("arr[0] is " + arr[0]);
        System.out.println("arr[1] is " + arr[1]);
        System.out.println("arr[2] is " + arr[2]);
        System.out.println("数组的长度是" + arr.length);
        System.out.println("------------------");

        //数组的静态初始化
        //类型[]数组名=new 类型[]{元素，元素，...}
        //类型[]数组名={元素，元素，...}

        //2.7.2数组的常见操作(数组的遍历，最值的获取，数组的排序)
        //1.数组的遍历
        //定义数组
        int[] arr1 = {2, 4, 6, 8, 2, 4, 0, 3, 5, 7, 9};
        //利用for循环实现遍历数组，并求和
        int sum = 0;
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i]);
            sum = sum + arr1[i];
        }
        System.out.println("该数组的所有数据之和为：" + sum);
        System.out.println("----");

        //定义一个数组，存储1,2,3,4,5,6,7,8,9,10
        int[] arr2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        int count = 0;
        //遍历数组得到每一个元素，统计数组里面一共有多少个能被3整除的数字(取到的模不等于3，)
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr2[i]);
            if (arr2[i] % 3 == 0) {
                System.out.println(i);
                count++;
            }
        }
        System.out.println("数组里面一共有" + count + "个能被3整除的数字");
        System.out.println("----");

        //2.最值的获取
        //定义数组
        int[] arr3 = {8, 14, 25, 13, 29, -5, 85};
        //定义临时变量 max、min，
        int max = arr3[0];
        int min = arr3[0];
        for (int i = 0; i < arr3.length; i++) {
            if (arr3[i] < min) {
                min = arr3[i];
            }
            if (arr3[i] > max) {
                max = arr3[i];
            }
        }
        System.out.println("min:" + min);
        System.out.println("max:" + max);
        System.out.println("----");

        //3.数组的排序
        int[] arr4 = {9, 8, 3, 5, 4};
        System.out.println("冒泡排序前：");
        printArry(arr4);
        bubbleSort(arr4);
        System.out.println("冒泡排序后：");
        printArry(arr4);
        System.out.println("------------------");

        //2.7.3二维数组
        // 常见三种定义方式
        //数据类型[][]数组名=new数据类型[行的个数][列的个数];
        //数据类型[][]数组名=new int[行的个数][];
        //数据类型[][]数组名={{第0行初始值},{第1行初始值},...,{第n行初始值}}};
        //统计一个公司3个销售小组中每个小组的总销售额和总个公司的销售额
        //定义一个3行(长度)的二维数组
        int[][]arr5=new int[3][];
        //分别给3行数组进行赋值
        arr5[0]=new int[]{22,33,12};
        arr5[1]=new int[]{21,30,20};
        arr5[2]=new int[]{19,25,23};
        //记录销售总额
        int sum1=0;
        //用for循环遍历数组元素
        for(int o=0;o<arr5.length;o++){
            int groupsum=0;
            //用for循环遍历小组内的销售总额
            for(int j=0;j<arr5[o].length;j++){
                System.out.println("第"+(o+1)+"小组的第"+(j+1)+"位的销售额为："+arr5[o][j]+"万元");
                groupsum=groupsum+arr5[o][j];
            }
            sum1=sum1+groupsum;
            System.out.println("第"+(o+1)+"小组的总销售额为："+groupsum+"万元");
            System.out.println("---------------");
        }
        System.out.println("该公司总销售额为："+sum1+"万元");
        System.out.println("------------------");
    }

    //定义打印数组元素的方法
    public static void printArry(int[] arr4) {
        //循环遍历数组的元素
        for (int a = 0; a < arr4.length; a++) {
            System.out.println(arr4[a] + "");
        }
        System.out.println("\n");
    }

    //定义数组排序的方法
    public static void bubbleSort(int[] arr4) {
        //定义外层循环
        for (int a = 0; a < arr4.length - 1; a++) {
            //定义内层循环
            for (int b = 0; b < arr4.length - a - 1; b++) {
                //比较相邻元素
                if (arr4[b] > arr4[b + 1]) {
                    int temp = arr4[b];
                    arr4[b] = arr4[b + 1];
                    arr4[b + 1] = temp;
                }
            }
            System.out.println("第" + (a + 1) + "轮排序后：");
            printArry(arr4);
        }
    }
}
