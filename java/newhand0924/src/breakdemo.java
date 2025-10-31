public class breakdemo {
    public static void main(String[] args) {
        labelclass:
        for (int a = 1; a <= 3; a++) {
            //遍历班级
            for (int b = 1; b <= 10; b++) {
                //遍历改班级的学生
                System.out.println("班级编号为：" + a + ",同学编号为" + b);
                if (a == 2 && b == 5) {
                    break labelclass;
                }
            }
            System.out.println();
        }
        System.out.println("____________");
        int i, j;
        for (i = 1; i <= 7; i++) {//外层循环
            for (j = 1; j <= i; j++) {//内层循环
                if (i > 5) {
                    break;//跳出内层循环
                }
                System.out.print("*");
            }
            System.out.println("i=" + i);
        }
        System.out.println("____________");
        int c, d;
        for (c = 1; c <= 6; c++) {
            if (c > 4) {
                break;
            }
            for (d = 1; d <= c; d++) {
                System.out.print("*");
            }
            System.out.println("\n");
        }
    }
}
