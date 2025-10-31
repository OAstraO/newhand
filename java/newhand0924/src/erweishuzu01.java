public class erweishuzu01 {
    public static void main(String[]args){
        /*常见的二维数组的定义方式
        int[][](名)=new int[?(几行)][?(几列)]
        int[][](名)=new int[?(几行)][]（空的表示不确定个数）
        知道具体的数据可以直接指出
        int[][](名)={{}，{}，{}};
         */
        //统计一个公司3个销售小组中每个小组的总销售额和总个公司的销售额
        //定义一个3行(长度)的二维数组
        int[][]arr=new int[3][];
        //分别给3行数组进行赋值
        arr[0]=new int[]{22,33,12};
        arr[1]=new int[]{21,30,20};
        arr[2]=new int[]{19,25,23};
        //记录销售总额
        int sum=0;
        //用for循环遍历数组元素
        for(int i=0;i<arr.length;i++){
            int groupsum=0;
            //用for循环遍历小组内的销售总额
            for(int j=0;j<arr[i].length;j++){
                System.out.println("第"+(i+1)+"小组的第"+(j+1)+"位的销售额为："+arr[i][j]+"万元");
                groupsum=groupsum+arr[i][j];
            }
            sum=sum+groupsum;
            System.out.println("第"+(i+1)+"小组的总销售额为："+groupsum+"万元");
            System.out.println("---------------");
        }
        System.out.println("该公司总销售额为："+sum+"万元");
    }
}
