package second;

public class example03 {
    static {
        System.out.println("静态代码块");
    }

    {
        System.out.println("构造代码块");
    }
    public example03() {
        System.out.println("构造方法");
    }
    void localBlock() {
        {
            System.out.println("局部代码块");
        }
    }
    public static void main(String[] args) {
        example03 e1 = new example03();
        e1.localBlock();
        System.out.println("-----------------");
        example03 e2 = new example03();
        e2.localBlock();
    }
}
