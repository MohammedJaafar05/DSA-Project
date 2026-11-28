package navigation;

/** Shortest path between buildings using Dijkstra's algorithm. */
public class PathFinder {
    private final CampusGraph graph;

    public PathFinder(CampusGraph graph) {
        this.graph = graph;
    }

    /** Returns building names along the shortest path from -> to, or null if unreachable. */
    public String[] shortestPath(String from, String to) {
        // TODO Person 1: Dijkstra with dist[], prev[], visited[] arrays; rebuild path from prev[]
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns the total distance of the shortest path, or -1 if unreachable. */
    public int shortestDistance(String from, String to) {
        // TODO Person 1
        throw new UnsupportedOperationException("TODO");
    }
}
