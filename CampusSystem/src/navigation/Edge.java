package navigation;

/** A weighted path to another building. Edges form a linked list (adjacency list) per building. */
public class Edge {
    private final int to;         // index of destination building in CampusGraph
    private final int distance;   // metres
    private Edge next;            // next edge in this building's adjacency list

    public Edge(int to, int distance, Edge next) {
        this.to = to;
        this.distance = distance;
        this.next = next;
    }

    public int getTo() { return to; }
    public int getDistance() { return distance; }
    public Edge getNext() { return next; }
    public void setNext(Edge next) { this.next = next; }
}
