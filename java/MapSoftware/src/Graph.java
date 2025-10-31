import java.util.*;
//图
class Graph {
    //声明私有成员变量adjacencyList
    // 键：String, 值：List<Edge>
    private Map<String, List<Edge>> adjacencyList;
    // 构造函数
    public Graph() {
        // 初始化
        this.adjacencyList = new HashMap<>();
    }
    //定义一个公共方法addVertex
    public void addVertex(String vertex) {
        //添加新顶点
        adjacencyList.putIfAbsent(vertex, new ArrayList<>());
    }
    //定义一个公共方法addEdge
    public void addEdge(String from, String to, double weight) {
        //添加边
        adjacencyList.get(from).add(new Edge(to, weight));
        adjacencyList.get(to).add(new Edge(from, weight)); // 无向图
    }
    //定义一个公共方法getEdges
    public List<Edge> getEdges(String vertex) {
        //返回给定顶点所有边的列表
        return adjacencyList.get(vertex);
    }
    //定义一个公共方法 getVertices
    public Set<String> getVertices() {
        //返回所有顶点集合
        return adjacencyList.keySet();
    }
}
//表示图中的边
class Edge {
    String to;//存储边的目标顶点
    double weight;//存储边的权重
//构造函数
    public Edge(String to, double weight) {
        this.to = to;
        this.weight = weight;
    }
}
