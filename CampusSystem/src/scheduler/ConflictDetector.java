package scheduler;

/**
 * Builds a conflict graph (edge = two courses overlap, adjacency matrix)
 * and explores it with BFS / DFS to find clashing courses.
 */
public class ConflictDetector {
    private Course[] courses = new Course[20];
    private int count = 0;
    private boolean[][] conflict; // filled by buildConflictGraph()

    public void addCourse(Course c) {
        // TODO Person 4: grow if full, courses[count++] = c
        throw new UnsupportedOperationException("TODO");
    }

    /** Fills conflict[i][j] = courses[i].overlapsWith(courses[j]) for i != j. */
    public void buildConflictGraph() {
        // TODO Person 4
        throw new UnsupportedOperationException("TODO");
    }

    /** BFS from a course: every course connected to it through clashes. */
    public Course[] bfsConflicts(String code) {
        // TODO Person 4: your own array queue + visited[]
        throw new UnsupportedOperationException("TODO");
    }

    /** DFS from a course: same courses as BFS, different visiting order. */
    public Course[] dfsConflicts(String code) {
        // TODO Person 4: recursive helper + visited[]
        throw new UnsupportedOperationException("TODO");
    }

    /** Prints every pair of clashing courses. */
    public void printConflicts() {
        // TODO Person 4
        throw new UnsupportedOperationException("TODO");
    }
}
