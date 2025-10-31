package five_api;
import java.util.Scanner;
//判断不同位数的自幂数有几个

public class Mathdemo3 {
    public static void main(String[] args) {
        for(int i=10;i<99;i++){
            int ge=i%10;
            int shi=i/10%10;
            double sum=Math.pow(ge,2)+Math.pow(shi,2);
            if(sum==i){
            System.out.println(i);
            }
        }
    }
}
