import java.util.Map;
import java.util.HashMap;//基于 哈希表实现，具有 快速 的 查找 和 插入 操作，适用于需要 快速查找 键值对的场景。
//格式 Map<String, Integer> scores = new HashMap<>();
import java.util.TreeMap;//基于 红黑树实现，可以对键进行 排序 ，并提供了一系列与 排序相关的方法，适用于需要对键进行排序的场景。
import java.util.LinkedHashMap;//基于 哈希表 和 链表 实现，保持 键值对的 插入顺序 ，适用于需要保持插入顺序的场景。
public class map {
    /*以下是一些常用的HashMap方法：
put(K key, V value): 将指定的 键值对 添加 到HashMap中。
remove(Object key): 从HashMap中 移除 指定键的 键值对。
get(Object key): 返回 指定键对应的值。
containsKey(Object key): 检查 HashMap中是否包含指定的 键。
containsValue(Object value): 检查 HashMap中是否包含指定的 值。
size(): 返回HashMap中键值对的数量。*/
    public static void main(String[] args) {
        //创建一个HashMap实例，
            Map<String, Integer> scores = new HashMap<>();
            //添加一些学生的分数。
            scores.put("Alice", 90);
            scores.put("Bob", 80);
            scores.put("Charlie", 95);

            System.out.println("Scores: " + scores);
            //通过键获取了对应的值
            scores.remove("Bob");
            System.out.println("Scores after removal: " + scores);

            int aliceScore = scores.get("Alice");//这里定义好了下面就不用重复定义
            System.out.println("Alice's score: " + aliceScore);
       //检查HashMap中是否包含特定的键。
            boolean containsCharlie = scores.containsKey("Charlie");//这里定义好了下面就不用重复定义
            System.out.println("Contains Charlie: " + containsCharlie);
        System.out.println("----------------------");
            /*以下是一些常用的TreeMap方法：
put(K key, V value): 将指定的键值对 添加 到TreeMap中。
remove(Object key): 从TreeMap中 移除 指定键的键值对。
get(Object key): 返回 指定键对应的值。
containsKey(Object key): 检查TreeMap中是否 包含 指定的键。
size(): 返回TreeMap中键值对的数量。
firstKey(): 返回TreeMap中的 第一个键。
lastKey(): 返回TreeMap中的 最后一个键。 */
               //创建一个TreeMap实例，
                Map<String, Integer> score = new TreeMap<>();
               //添加一些学生的分数。
                score.put("Alice", 90);
                score.put("Bob", 80);
                score.put("Charlie", 95);
               //由于TreeMap基于红黑树实现，键的顺序将根据键的自然顺序进行排序。
                System.out.println("Scores: " + score);
               //从TreeMap中移除了一个键值对，
                scores.remove("Bob");
                System.out.println("Scores after removal: " + score);
              // int aliceScore = scores.get("Alice");
                System.out.println("Alice's score: " + aliceScore);
                System.out.println("----------------------");
              /*//使用firstKey()和lastKey()方法获取了TreeMap中的第一个和最后一个键。
                String firstKey = scores.firstKey();
                String lastKey = scores.lastKey();
                System.out.println("First key: " + firstKey);
                System.out.println("Last key: " + lastKey);*/
        /*以下是一些常用的LinkedHashMap方法：
put(K key, V value): 将指定的键值对 添加 到LinkedHashMap中。
remove(Object key): 从LinkedHashMap中 移除 指定键的键值对。
get(Object key): 返回指定键对应的值。
containsKey(Object key): 检查LinkedHashMap中是否包含指定的键。
size(): 返回LinkedHashMap中键值对的数量.*/
               //创建一个LinkedHashMap实例，
                Map<String, Integer> scoress = new LinkedHashMap<>();
                //添加了一些学生的分数。
                scoress.put("Alice", 90);
                scoress.put("Bob", 80);
                scoress.put("Charlie", 95);

                System.out.println("Scores: " + scoress);
                //从LinkedHashMap中移除了一个键值对，并通过键获取了对应的值。
                scores.remove("Bob");
                System.out.println("Scores after removal: " + scoress);

               // int aliceScore = scores.get("Alice");
                System.out.println("Alice's score: " + aliceScore);
                 //我们检查LinkedHashMap中是否包含特定的键
               // boolean containsCharlie = scores.containsKey("Charlie");
                System.out.println("Contains Charlie: " + containsCharlie);
        }
    }


