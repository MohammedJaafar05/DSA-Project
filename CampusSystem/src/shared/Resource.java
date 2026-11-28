package shared;

/** A bookable campus resource (room, lab, hall...). Shared by all modules. */
public class Resource {
    private final String id;
    private final String name;
    private final String type;      // e.g. "Lab", "Study Room", "Lecture Hall"
    private final int capacity;
    private final String building;  // one of Buildings.*
    private boolean available;
    private int popularity;         // times booked/searched

    public Resource(String id, String name, String type, int capacity, String building) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.capacity = capacity;
        this.building = building;
        this.available = true;
        this.popularity = 0;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public int getCapacity() { return capacity; }
    public String getBuilding() { return building; }
    public boolean isAvailable() { return available; }
    public int getPopularity() { return popularity; }

    public void setAvailable(boolean available) { this.available = available; }
    public void increasePopularity() { popularity++; }

    @Override
    public String toString() {
        return String.format("%-6s %-20s %-13s cap=%-4d %-12s %-10s pop=%d",
                id, name, type, capacity, building, available ? "available" : "booked", popularity);
    }
}
