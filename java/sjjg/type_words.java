import java.util.Random;
import java.util.Scanner;

public class type_words {
    private static final String[] WORDS = {
            "apple", "banana", "cherry", "date", "elderberry", "fig", "grape", "honeydew", "kiwi", "lemon"
    };
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        // 随机选择一个单词
        String wordToType = WORDS[random.nextInt(WORDS.length)];
        System.out.println("你需要输入这个单词: " + wordToType);
        // 给用户3秒钟的准备时间
        System.out.println("准备好后按 Enter 键...");
        scanner.nextLine();
        // 等待用户按 Enter
        System.out.println("开始！");
        // 记录开始时间
        long startTime = System.nanoTime();
        // 读取用户输入
         String userInput = scanner.nextLine();
         // 记录结束时间
         long endTime = System.nanoTime();
         // 计算时间差
         long timeTaken = endTime - startTime;
         // 将时间转换为秒
         double secondsTaken = (double) timeTaken / 1_000_000_000;
         // 评估用户输入的结果
        if (userInput.equals(wordToType)) {
            System.out.printf("输入正确！用时 %.2f 秒。\n", secondsTaken);
        } else { System.out.println("输入错误！你输入的是: " + userInput);
            System.out.println("正确的单词是: " + wordToType);
        }
//        关闭Scanner并释放与其相关联的资源
        scanner.close();
    }
}