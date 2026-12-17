package scheduler;

public class Course {
    private final String code;
    private final String name;
    private final String day;    
    private final int startHour;  
    private final int endHour;    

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

    //True if both courses are on the same day and their hours overlap.
    public boolean overlapsWith(Course other) {
        // End hour is conflicts are not accounted for.
        return day.equalsIgnoreCase(other.day)
                && startHour < other.endHour
                && other.startHour < endHour;
    }

    @Override
    public String toString() {
        return String.format("%s %s (%s %02d:00-%02d:00)", code, name, day, startHour, endHour);
    }
}
