import java.util.*;
import java.util.stream.Collectors;

//定义一个Location类
class Location {
    String name;

    public Location(String name) {
        this.name = name;
    }
    //注解声明toString方法将重写其父类（Object）的toString方法。
    @Override
    public String toString() {
        //返回Location对象的字符串表示形式，默认情况下返回name的值。
        return name;
    }
    //重写 equals 方法，比较两个 Location 对象是否相等，根据 name 属性进行比较。
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Location location = (Location) obj;
        return Objects.equals(name, location.name);
    }
    //重写 hashCode 方法，返回基于 name 属性的哈希码，确保在哈希表中使用时，具有相同 name 的对象会映射到相同的哈希桶。
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

//定义一个Graph类，包含一个 adjacencyList 属性，用来存储图的邻接表。
class Graph {
    //Map 的键是 Location 对象，值是另一个 Map，其中键也是 Location 对象，值是到该地点的距离。
    private Map<Location, Map<Location, Integer>> adjacencyList;
    public Graph() {
        //定义了Graph类的构造函数，它初始化adjacencyList为一个新的HashMap。
        this.adjacencyList = new HashMap<>();
    }

    //定义一个公共方法，用于向图中添加位置。
    public void addLocation(Location location) {
        //putIfAbsent 方法会检查 location 是否已经作为键存在于 adjacencyList 中：
        //如果 location 不存在，putIfAbsent 会将 location 作为键，添加一个新的空的 ArrayList 作为值。
        // 这样就为 location 初始化了一个邻接列表，表示该地点还没有任何邻接节点。
        adjacencyList.putIfAbsent(location, new HashMap<>());
    }

   //from 和 to 是 Location 类型，表示图中两个地点之间的连接。
    //distance 是 int 类型，表示从 from 到 to 的距离。
    public void addConnection(Location from, Location to, int distance) {
        //computeIfAbsent 方法用于在 adjacencyList 中查找键 from。如果 from 不存在于 adjacencyList 中，则会调用提供的函数来计算并插入一个新值。
        //k -> new HashMap<>(): 这是一个 Lambda 表达式，表示如果 from 不存在，将会创建一个新的 HashMap 作为 from 的邻接表。
        //.put(to, distance): 在 from 的邻接表中，添加一个条目，键是 to，值是 distance。
        // 这表示 from 到 to 有一条距离为 distance 的路径。
        adjacencyList.computeIfAbsent(from, k -> new HashMap<>()).put(to, distance);
        adjacencyList.computeIfAbsent(to, k -> new HashMap<>()).put(from, distance); // 无向图
    }

    //定义了一个公共方法，用于使用深度优先搜索（DFS）找到从起点到终点的路径。
    public List<Location> dfs(Location start, Location end) {
        //Set<Location> visited: 创建一个 HashSet 来存储已经访问过的地点，以避免重复访问并检测循环。
        Set<Location> visited = new HashSet<>();
        //List<Location> path: 创建一个 ArrayList 来存储搜索路径中的地点。
        List<Location> path = new ArrayList<>();
        //dfsHelper: 调用一个辅助方法 dfsHelper 来执行实际的深度优先搜索算法。这个方法会递归地搜索路径。
        dfsHelper(start, end, visited, path);
        //如果没有找到路径，path 将保持为空。
        return path;
    }

    //定义了一个私有辅助方法，用于递归实现DFS。
    private void dfsHelper(Location current, Location end, Set<Location> visited, List<Location> path) {
        //将当前节点 current 加入到已访问的集合中，防止重复访问。
        visited.add(current);
        //将 current 添加到路径 path 中，表示我们当前在探索以 current 为结尾的路径。
        path.add(current);
        //如果当前节点 current 等于目标节点 end，表示我们找到了从起点到终点的路径
        if (current.equals(end)) {
            //搜索成功
            return;
        }

        for (Location neighbor : adjacencyList.getOrDefault(current, Collections.emptyMap()).keySet()) {
            //对于每个未访问过的邻居节点
            if (!visited.contains(neighbor)) {
                //递归调用 dfsHelper 来搜索从这个邻居节点到 end 的路径。
                dfsHelper(neighbor, end, visited, path);
                if (path.get(path.size() - 1).equals(end)) {
                    //已经找到了完整路径
                    return;
                }
            }
        }
        //在当前节点的所有邻居中都没有找到路径
        //从路径中移除最后一个节点（即当前节点），因为它不是通往终点的有效路径的一部分
        path.remove(path.size() - 1);// 回溯
    }


    //实现 Dijkstra 算法，初始化距离 Map，所有节点到起点的距离设为 Integer.MAX_VALUE，起点距离设为 0。
    public Map<Location, Integer> dijkstra(Location start) {
        //distances: 创建一个映射，用于存储从起点到图中所有其他地点的距离。初始时，所有地点到起点的最短距离设为 Integer.MAX_VALUE，表示无限大。
        Map<Location, Integer> distances = adjacencyList.keySet().stream()
                .collect(Collectors.toMap(loc -> loc, loc -> Integer.MAX_VALUE));
        //将起始地点的距离设置为0，因为从起点到起点本身的距离是0。
        distances.put(start, 0);
        //创建一个优先级队列，按距离排序，最小距离的节点优先出队。
        PriorityQueue<Map.Entry<Location, Integer>> priorityQueue = new PriorityQueue<>(
                Comparator.comparingInt(Map.Entry::getValue));
        priorityQueue.add(new AbstractMap.SimpleEntry<>(start, 0));
        //visited: 一个集合，用于跟踪已经处理过的节点，避免重复处理。
        Set<Location> visited = new HashSet<>();
        //开始 Dijkstra 算法的主循环，处理未访问的节点持续从优先级队列中取出距离最小的节点，直到队列为空。
        while (!priorityQueue.isEmpty()) {
            Map.Entry<Location, Integer> currentEntry = priorityQueue.poll();
            Location current = currentEntry.getKey();
            int currentDistance = currentEntry.getValue();
            //如果当前节点已经被访问过，则跳过它；否则，将其标记为已访问。
            if (visited.contains(current)) {
                continue;
            }
            visited.add(current);
            //对当前节点的每个邻居，计算新的距离，如果比已知距离小，则更新并将邻居加入队列。
            //newDist = currentDistance + distance: 计算从起点到邻居节点的新距离。
            adjacencyList.getOrDefault(current, Collections.emptyMap()).forEach((neighbor, distance) -> {
                int newDist = currentDistance + distance;
                if (newDist < distances.get(neighbor)) {
                    distances.put(neighbor, newDist);
                    priorityQueue.add(new AbstractMap.SimpleEntry<>(neighbor, newDist));
                }
            });
        }
        return distances;
    }
}

//定义一个Main类，包含预设的 Location 数组、图对象 map 和 Scanner 对象用于用户输入。
public class Main {
    // 预设的五个地点
    private static final Location[] LOCATIONS = {
            new Location("A"), new Location("B"), new Location("C"),
            new Location("D"), new Location("E")
    };
    private Graph map;
    private Scanner scanner;
    //构造函数，初始化图和 Scanner，然后调用 initializeGraph 方法。
    public Main() {
        this.map = new Graph();
        this.scanner = new Scanner(System.in);
        initializeGraph();
    }
    //初始化图，添加地点和连接，连接包括距离信息。
    private void initializeGraph() {
        for (Location loc : LOCATIONS) {
            map.addLocation(loc);
        }
        // 添加连接
        map.addConnection(LOCATIONS[0], LOCATIONS[1], 10); // A to B
        map.addConnection(LOCATIONS[0], LOCATIONS[2], 10); // A to C
        map.addConnection(LOCATIONS[1], LOCATIONS[2], 15); // B to C
        map.addConnection(LOCATIONS[1], LOCATIONS[3], 15); // B to D
        map.addConnection(LOCATIONS[2], LOCATIONS[3], 12); // C to D
        map.addConnection(LOCATIONS[2], LOCATIONS[4], 12); // C to E
        map.addConnection(LOCATIONS[3], LOCATIONS[4], 10); // D to E
    }

    public void run() {
        while (true) {
            System.out.println("请选择操作:");
            System.out.println("1. 查找路线");
            System.out.println("2. 查找最短路径");
            System.out.println("3. 退出");
            int choice = scanner.nextInt();
            if(choice == 3) break;

            Location start = selectLocation("请选择您的起点 (A/B/C/D/E): ");
            Location end = selectLocation("请选择您的终点 (A/B/C/D/E): ");

            if (choice == 1) {
                findRoute(start, end);
            } else if (choice == 2) {
                findShortestPath(start, end);
            }
        }
        scanner.close();
    }
    //帮助用户选择地点的方法，确保输入的地点是有效的。
    private Location selectLocation(String prompt) {
        while (true) {
            //打印出传入的提示信息，引导用户输入地点名称。
            System.out.println(prompt);
            //scanner.next(): 从用户获取输入。scanner 是预定义的 Scanner 对象，用于读取用户输入。
            //.toUpperCase(): 将用户输入转换为大写字母
            String input = scanner.next().toUpperCase();
            //遍历一个预定义的 Location 数组或集合 LOCATIONS，其中包含所有有效的地点。
            for (Location loc : LOCATIONS) {
                //检查输入的字符串是否与任何一个 Location 对象的 name 属性匹配。
                // 如果找到匹配，方法返回该 Location 对象。
                if (loc.name.equals(input)) {
                    return loc;
                }
            }
            System.out.println("无效的地点，请重新输入。");
        }
    }
    //使用 DFS 找到从 start 到 end 的路线并打印结果。
    private void findRoute(Location start, Location end) {
        //map.dfs(start, end)：这里调用了 map 对象上的 dfs 方法，
        // 这个方法应该实现了深度优先搜索（Depth-First Search）算法来找到从 start 到 end 的路径。
        // dfs 方法返回一个 List<Location>，代表找到的路径。
        List<Location> route = map.dfs(start, end);
        //检查 dfs 方法返回的路径列表是否为空。
        if (route.isEmpty()) {
            System.out.println("没有找到从 " + start.name + " 到 " + end.name + " 的路线。");
        } else {
            System.out.println("从 " + start.name + " 到 " + end.name + " 的路线是: " + route);
        }
    }
    //使用 Dijkstra 算法找到从 start 到 end 的最短路径长度并打印结果。
    private void findShortestPath(Location start, Location end) {
        //map.dijkstra(start)：这里调用了 map 对象上的 dijkstra 方法，
        // 这个方法应该实现了Dijkstra算法，用于计算从 start 地点到图中所有其他地点的最短路径。
        // 方法返回一个 Map<Location, Integer>，其中键是地点，值是该地点到起点的距离。
        Map<Location, Integer> distances = map.dijkstra(start);
        //从 distances 映射中获取从 start 到 end 的最短路径长度。
        Integer shortestPathLength = distances.get(end);
        if (shortestPathLength == null || shortestPathLength == Integer.MAX_VALUE) {
            System.out.println("无法到达 " + end.name + " 从 " + start.name + " 出发。");
        } else {
            System.out.println("从 " + start.name + " 到 " + end.name + " 的最短路径长度是: " + shortestPathLength);
        }
    }

    public static void main(String[] args) {
        new Main().run();
    }
}