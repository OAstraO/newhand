package five_api;
//判断一个数是否是质数(简单版)

public class Mathdemo1 {
    //实参
    public static void main(String[] args) {
        System.out.println(isPrime(9));

    }
    //形参
    public static boolean isPrime(int number){
      for(int i=1;i<number;i++){
        if(number%i==0){
            return false;
        }
      }
    return true;
    }
}