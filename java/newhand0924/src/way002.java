public class way002 {
    public static void main(String[]args){
  way(5, 3, '*');
   way(4, 3, '+');
    way(7, 2, '#');
        System.out.println("-------------------------");
}

    public static void way(int x, int y, char c) {
        if (c == '+') {
            int temp = x + y;
            System.out.println("结果为" + temp);
        } else if (c == '-') {
            int temp = x * y;
            System.out.println("结果为" + temp);
        } else if (c == '*') {
            int temp = x % y;
            System.out.println("结果为" + temp);
        } else if (c == '%') {
            int temp = x - y;
            System.out.println("结果为" + temp);
        } else {
            System.out.println("符号错误");
        }
    }
}
