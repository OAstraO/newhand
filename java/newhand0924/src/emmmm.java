public class emmmm {
    public static void main(String[] args) {
        String words = "hello java,hello php";
        System.out.println("原始字符串是'" + words + "'");
        System.out.println("replace(\"hello\",\"你好\")结果：" + words.replace("hello", "你好 "));
        words = "hr's dog";
        System.out.println("原始字符串是'" + words + "'");
        System.out.println("replace(\"r's\",\"is\")结果：" + words.replace("r's", "is"));
    }
}