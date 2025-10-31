package five_api;
//判断一个数是否是质数(根据其平方根判断左侧是否有其因子)

public class Mathdemo2 {
    public static void main(String[] args) {
        System.out.println(isP(788));
    }
    public static boolean isP(int number){
        int count=0;
        for(int i=2;i<Math.sqrt(number);i++){
            count++;
            if(number%i==0){
                return false;
            }
        }
        System.out.println(count);
        return true;
    }
}

