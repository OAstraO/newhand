import java.util.Scanner;
//a为每种水果
public class ContinueLabel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //b为香蕉
        //c为苹果
        int b=sc.nextInt();
        int c=sc.nextInt();
        for (int a = 1; a <= 3; a++) {
            if (b<c) {
                continue;
            }
        }
    }
}
