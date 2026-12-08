package navigation;

import java.util.Arrays;

/** Shortest path between buildings using Dijkstra's algorithm. */
public class PathFinder {
    private static final int INF = Integer.MAX_VALUE;
    private final CampusGraph graph;

    public PathFinder(CampusGraph graph) {
        this.graph = graph;
    }

    /** Returns building names along the shortest path from -> to, or null if unreachable. */
    public String[] shortestPath(String from, String to) {
        int src = graph.indexOf(from);
        int dst = graph.indexOf(to);
        if (src < 0 || dst < 0) return null;
        int[] prev = new int[graph.size()];
        if (dijkstra(src, prev)[dst] == INF) return null;

        // walk prev[] back from dst to count, then fill the path back-to-front
        int count = 1;
        for (int v = dst; v != src; v = prev[v]) count++;
        String[] path = new String[count];
        for (int v = dst; count > 0; v = prev[v]) path[--count] = graph.getName(v);
        return path;
    }

    /** Returns the total distance of the shortest path, or -1 if unreachable. */
    public int shortestDistance(String from, String to) {
        int src = graph.indexOf(from);
        int dst = graph.indexOf(to);
        if (src < 0 || dst < 0) return -1;
        int d = dijkstra(src, new int[graph.size()])[dst];
        return d == INF ? -1 : d;
    }

    /** Array-based Dijkstra, O(V^2). Fills prev[] and returns dist[] (INF = unreachable). */
    private int[] dijkstra(int src, int[] prev) {
        int n = graph.size();
        int[] dist = new int[n];
        boolean[] visited = new boolean[n];
        Arrays.fill(dist, INF);
        Arrays.fill(prev, -1);
        dist[src] = 0;

        for (int round = 0; round < n; round++) {
            // pick the closest unvisited building
            int u = -1;
            for (int i = 0; i < n; i++) {
                if (!visited[i] && dist[i] != INF && (u < 0 || dist[i] < dist[u])) u = i;
            }
            if (u < 0) break; // everything left is unreachable
            visited[u] = true;

            for (Edge e = graph.getEdges(u); e != null; e = e.getNext()) {
                int v = e.getTo();
                int nd = dist[u] + e.getDistance();
                if (!visited[v] && nd < dist[v]) {
                    dist[v] = nd;
                    prev[v] = u;
                }
            }
        }
        return dist;
    }
}
