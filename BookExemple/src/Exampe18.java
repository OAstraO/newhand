public class Exampe18 {
    public static void main(String[] args) {
        int sum1=0;
        int sum2=0;
        for(int i=0;i<=100;i++){
            if(i%2==0){
                continue;
            }//跳过偶数
            System.out.println(i+",,,,,"+sum1);
            sum1+=i;//奇数相加
        }

        
        for(int j=0;j<=100;j++){
            if(j%2!=0){
                continue;
            }//跳过奇数
                System.out.println(j+"!!!!!!!!!!!!!"+sum2);
            sum2+=j;//偶数相加
        }
        System.out.println(sum1);
        System.out.println(sum2);
    }
}
