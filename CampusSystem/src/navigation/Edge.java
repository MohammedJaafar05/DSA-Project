package navigation;

public class Edge {
    
    private final int to;         
    private final int distance;   
    private Edge next;            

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
