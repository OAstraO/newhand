public class a2 {
    public static void main(String[] args) {
        //遍历数组——数组拷贝
        int[]arr1=new int[]{1,2,3,4,5,6,7,8,9,10};
        int[]arr2=new int[10];
        System.arraycopy(arr1,0,arr2,0,10);
        for (int j = 0; j < arr1.length; j++) {
            System.out.print(arr1[j]+" ");
        }System.out.println("  ");
        System.out.println("...................... ");
        for (int j1 = 0; j1 < arr2.length; j1++) {
            System.out.print(arr1[j1]+" ");
        }System.out.println("  ");
        System.out.println("...................... ");

            //判断质数
            long start=System.currentTimeMillis();
            for(int i = 0; i<=10000; i++){
                //boolean flag=isPrimel(i);
                boolean flag=isPrimel1(i);
                if(flag){
                    System.out.println(i);
                }
            }
            long end=System.currentTimeMillis();
            System.out.println(end-start);

    }
    //判断质数
    public static boolean isPrimel(int number){
        for (int i=2;i<number;i++){
            if (number%i==0){
                return false;
            }
        }
        return true;
    }
    //改进一下
    public static boolean isPrimel1(int number){
        for (int i=2;i<=Math.sqrt(number);i++){
            if (number%i==0){
                return false;
            }
        }
        return true;
    }
}
