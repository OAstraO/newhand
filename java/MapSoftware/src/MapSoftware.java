public class MapSoftware {
    public static void main(String[] args) {
        // 创建图
        Graph graph = new Graph();
        BinarySearchTree bst = new BinarySearchTree();

        // 添加地点和路径
        String[] locations = {"A", "B", "C", "D"};
        for (String location : locations) {
            graph.addVertex(location);
            bst.insert(location);
        }

        graph.addEdge("A", "B", 10);
        graph.addEdge("B", "C", 15);
        graph.addEdge("A", "C", 20);
        graph.addEdge("C", "D", 5);

        // 查找地点
        if (bst.search("A")) {
            System.out.println("Location A is in the map.");
        }

        // 使用Dijkstra算法找到最短
    }
}