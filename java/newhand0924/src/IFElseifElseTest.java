public class IFElseifElseTest {
    public static void main(String[] args) {

        int hot = 31;

        if (hot < 50) {

            System.out.println("这是低热量的水果");

        } else if (50 < hot && hot < 100) {

            System.out.println("这是中等热量的水果");

        } else {

            System.out.println("这是高热量的水果");

        }

    }
}
