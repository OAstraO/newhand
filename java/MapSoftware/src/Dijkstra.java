import java.util.*;

public class Dijkstra {
    public static Map<String, Double> dijkstra(Graph graph, String start) {
        Map<String, Double> distances = new HashMap<>();
        PriorityQueue<Edge> priorityQueue = new PriorityQueue<>((a, b) -> Double.compare(a.weight, b.weight));

        // 初始化距离表
        for (String vertex : graph.getVertices()) {
            distances.put(vertex, Double.POSITIVE_INFINITY);
        }
        distances.put(start, 0.0);

        // 开始Dijkstra算法
        priorityQueue.add(new Edge(start, 0.0));

        while (!priorityQueue.isEmpty()) {
            Edge currentEdge = priorityQueue.poll();
            String currentVertex = currentEdge.to;

            for (Edge edge : graph.getEdges(currentVertex)) {
                String nextVertex = edge.to;
                double newDistance = distances.get(currentVertex) + edge.weight;

                if (newDistance < distances.get(nextVertex)) {
                    distances.put(nextVertex, newDistance);
                    priorityQueue.add(new Edge(nextVertex, newDistance));
                }
            }
        }

        return distances;
    }
}
