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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Location location = (Location) obj;
        return Objects.equals(name, location.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

//定义一个Graph类
class Graph {
    //声明了一个私有成员变量adjacencyList，它是一个Map，键是Location对象，值是一个Map，包含相邻地点和距离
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

    //定义了一个公共方法，用于在两个位置之间添加连接(边)，并指定距离。
    public void addConnection(Location from, Location to, int distance) {
        adjacencyList.computeIfAbsent(from, k -> new HashMap<>()).put(to, distance);
        adjacencyList.computeIfAbsent(to, k -> new HashMap<>()).put(from, distance); // 无向图
    }

    //定义了一个公共方法，用于使用深度优先搜索（DFS）找到从起点到终点的路径。
    public List<Location> dfs(Location start, Location end) {
        Set<Location> visited = new HashSet<>();
        List<Location> path = new ArrayList<>();
        dfsHelper(start, end, visited, path);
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

    //定义了一个公共方法，用于使用Dijkstra算法找到从起点到图中所有其他位置的最短路径。
    public Map<Location, Integer> dijkstra(Location start) {
        Map<Location, Integer> distances = adjacencyList.keySet().stream()
                .collect(Collectors.toMap(loc -> loc, loc -> Integer.MAX_VALUE));
        distances.put(start, 0);

        PriorityQueue<Map.Entry<Location, Integer>> priorityQueue = new PriorityQueue<>(
                Comparator.comparingInt(Map.Entry::getValue));
        priorityQueue.add(new AbstractMap.SimpleEntry<>(start, 0));

        Set<Location> visited = new HashSet<>();

        while (!priorityQueue.isEmpty()) {
            Map.Entry<Location, Integer> currentEntry = priorityQueue.poll();
            Location current = currentEntry.getKey();
            int currentDistance = currentEntry.getValue();

            if (visited.contains(current)) {
                continue;
            }
            visited.add(current);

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

//定义一个Main类
public class Main {
    // 预设的五个地点
    private static final Location[] LOCATIONS = {
            new Location("A"), new Location("B"), new Location("C"),
            new Location("D"), new Location("E")
    };
    private Graph map;
    private Scanner scanner;

    public Main() {
        this.map = new Graph();
        this.scanner = new Scanner(System.in);
        initializeGraph();
    }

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

    private Location selectLocation(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.next().toUpperCase();
            for (Location loc : LOCATIONS) {
                if (loc.name.equals(input)) {
                    return loc;
                }
            }
            System.out.println("无效的地点，请重新输入。");
        }
    }

    private void findRoute(Location start, Location end) {
        List<Location> route = map.dfs(start, end);
        if (route.isEmpty()) {
            System.out.println("没有找到从 " + start.name + " 到 " + end.name + " 的路线。");
        } else {
            System.out.println("从 " + start.name + " 到 " + end.name + " 的路线是: " + route);
        }
    }

    private void findShortestPath(Location start, Location end) {
        Map<Location, Integer> distances = map.dijkstra(start);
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