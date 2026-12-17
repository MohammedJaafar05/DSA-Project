package booking;

//Higher priority = first.
public class Booking {
    private final int id;
    private final String studentName;
    private final String resourceId;
    private final String timeSlot;  
    private final int priority;     // 3 = staff, 2 = final-year, 1 = Student 

    public Booking(int id, String studentName, String resourceId, String timeSlot, int priority) {
        this.id = id;
        this.studentName = studentName;
        this.resourceId = resourceId;
        this.timeSlot = timeSlot;
        this.priority = priority;
    }

    public int getId() { return id; }
    public String getStudentName() { return studentName; }
    public String getResourceId() { return resourceId; }
    public String getTimeSlot() { return timeSlot; }
    public int getPriority() { return priority; }

    @Override
    public String toString() {
        return "#" + id + " " + studentName + " -> " + resourceId + " @ " + timeSlot + " (priority " + priority + ")";
    }
}
