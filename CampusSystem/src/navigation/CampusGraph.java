package navigation;

/** Undirected weighted graph of buildings, stored as an adjacency list (array of Edge lists). */
public class CampusGraph {
    private String[] names;   // building index -> name
    private Edge[] adjacency; // building index -> first edge
    private int size;

    public CampusGraph(int maxBuildings) {
        names = new String[maxBuildings];
        adjacency = new Edge[maxBuildings];
        size = 0;
    }

    /** Adds a building node. */
    public void addBuilding(String name) {
        // TODO Person 1: store name at index size, size++ (grow arrays if full)
        throw new UnsupportedOperationException("TODO");
    }

    /** Adds an undirected path between two buildings. */
    public void addPath(String from, String to, int distance) {
        // TODO Person 1: look up both indexes, prepend an Edge to each adjacency list
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns the index of a building, or -1 if not found. */
    public int indexOf(String name) {
        // TODO Person 1: linear scan over names (equalsIgnoreCase)
        throw new UnsupportedOperationException("TODO");
    }

    public String getName(int index) { return names[index]; }
    public Edge getEdges(int index) { return adjacency[index]; }
    public int size() { return size; }

    /** Prints every building and its neighbours with distances. */
    public void printMap() {
        // TODO Person 1
        throw new UnsupportedOperationException("TODO");
    }
}
