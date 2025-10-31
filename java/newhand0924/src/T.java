import java.util.Random;
public class T {
    final int a = new Random(10).nextInt();

    static final int b = new Random(10).nextInt();

    public static void main(String[] args) {

        T t1 = new T();

        T t2 = new T();

        System.out.println(t1.a);

        System.out.println(t1.b);

        System.out.println(t2.a);

        System.out.println(t2.b);

    }
}
