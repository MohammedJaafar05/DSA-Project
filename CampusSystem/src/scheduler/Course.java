package scheduler;

/** A course session held on a given day and time. */
public class Course {
    private final String code;
    private final String name;
    private final String day;     // "Mon", "Tue", ...
    private final int startHour;  // 24h, e.g. 9
    private final int endHour;    // exclusive, e.g. 11

    public Course(String code, String name, String day, int startHour, int endHour) {
        this.code = code;
        this.name = name;
        this.day = day;
        this.startHour = startHour;
        this.endHour = endHour;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public String getDay() { return day; }
    public int getStartHour() { return startHour; }
    public int getEndHour() { return endHour; }

    /** True if both courses are on the same day and their hours overlap. */
    public boolean overlapsWith(Course other) {
        // TODO Person 4
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public String toString() {
        return code + " " + name + " (" + day + " " + startHour + ":00-" + endHour + ":00)";
    }
}
