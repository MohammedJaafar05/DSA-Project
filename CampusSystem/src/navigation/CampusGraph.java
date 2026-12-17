package navigation;

import java.util.Arrays;

public class CampusGraph {
    private String[] names;   
    private Edge[] adjacency; 
    private int size;

    public CampusGraph(int maxBuildings) {
        names = new String[maxBuildings];
        adjacency = new Edge[maxBuildings];
        size = 0;
    }

    
    public void addBuilding(String name) {
        if (size == names.length) {
            int cap = Math.max(1, size * 2);
            names = Arrays.copyOf(names, cap);
            adjacency = Arrays.copyOf(adjacency, cap);
        }
        names[size++] = name;
    }

    public void addPath(String from, String to, int distance) {
        int a = indexOf(from);
        int b = indexOf(to);
        if (a < 0 || b < 0) {
            throw new IllegalArgumentException("Please check buildings name then try again .");
        }
        adjacency[a] = new Edge(b, distance, adjacency[a]);
        adjacency[b] = new Edge(a, distance, adjacency[b]);
    }

    public int indexOf(String name) {
        for (int i = 0; i < size; i++) {
            if (names[i].equalsIgnoreCase(name)) return i;
        }
        return -1;
    }

    public String getName(int index) { return names[index]; }
    public Edge getEdges(int index) { return adjacency[index]; }
    public int size() { return size; }

    public void printMap() {
        for (int i = 0; i < size; i++) {
            System.out.print(names[i]+ ": ");
            for (Edge e = adjacency[i]; e != null; e = e.getNext()) {
                System.out.print(" " + names[e.getTo()] + " (" + e.getDistance() + " m)");
            }
           System.out.print("\n"); 
        }
    }
}
