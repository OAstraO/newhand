public class shuzhizuizhi02 {
    public static void main(String[] args) {
        //定义一个二维数组，获取该数组中值最大与最小的元素。
        ////假设一维数组值为(8,14,25,13,29,-5, 85}，max=85，min=-5
        int[][] arr = new int[2][];
        //分别给2行数组进行赋值
        arr[0] = new int[]{8, 25, 29, 85};
        arr[1] = new int[]{14, 13, -5};
        int max = arr[0][0];
        int min = arr[0][0];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                }
                if (arr[i][j] > max) {
                    max = arr[i][j];
                }
            }
        }
        System.out.println(max);
        System.out.println(min);
    }
}

