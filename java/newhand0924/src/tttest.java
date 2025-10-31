import java.util.Arrays;
import java.util.Scanner;
public class tttest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nums = sc.next();
        String[] nums2 = nums.split(",");
        int brr [] = new int[nums2.length];
        for (int i = 0; i < nums2.length; i++) {
            brr[i] = Integer.parseInt(nums2[i]);
        }
        System.out.println(Arrays.toString(brr));
    }
}
