public class sx_find {
    public void c(int a[], int b) {
        int i = 0;
        while (i <= a.length - 1 && a[i] != b)
            i++;
        if (i >= a.length) {
            System.out.println("查找失败");
        } else {
            System.out.println("查找成功");
        }
    }
    public static void main(String[] args){
            int[]b={11,99,2,44,56,23,124,25,88};
            sx_find c1=new sx_find();
            c1.c(b,88);
    }
}
