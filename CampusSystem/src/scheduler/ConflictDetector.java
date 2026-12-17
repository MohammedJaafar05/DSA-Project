package scheduler;

import java.util.Arrays;


public class ConflictDetector {
    private Course[] courses = new Course[20];
    private int count = 0;
    private boolean[][] conflict; 

    public void addCourse(Course c) {
        if (count == courses.length) courses = Arrays.copyOf(courses, courses.length * 2);
        courses[count++] = c;
    }

    public void buildConflictGraph() {
        conflict = new boolean[count][count];
        for (int i = 0; i < count; i++) {
            for (int j = i + 1; j < count; j++) {
                boolean clash = courses[i].overlapsWith(courses[j]);
                conflict[i][j] = clash;
                conflict[j][i] = clash; 
            }
        }
    }

    public Course[] bfsConflicts(String code) {
        int start = indexOf(code);
        if (start == -1) return new Course[0];
        boolean[] visited = new boolean[count];
        int[] queue = new int[count];
        int head = 0, tail = 0;
        Course[] result = new Course[count];
        int found = 0;

        visited[start] = true;
        queue[tail++] = start;
        while (head < tail) {
            int current = queue[head++];
            for (int next = 0; next < count; next++) {
                if (conflict[current][next] && !visited[next]) {
                    visited[next] = true;
                    queue[tail++] = next;
                    result[found++] = courses[next];
                }
            }
        }
        return Arrays.copyOf(result, found);
    }

    public Course[] dfsConflicts(String code) {
        int start = indexOf(code);
        if (start == -1) return new Course[0];
        boolean[] visited = new boolean[count];
        Course[] result = new Course[count];
        int found = dfs(start, visited, result, 0);
        return Arrays.copyOf(result, found);
    }

    private int dfs(int current, boolean[] visited, Course[] result, int found) {
        visited[current] = true;
        for (int next = 0; next < count; next++) {
            if (conflict[current][next] && !visited[next]) {
                result[found++] = courses[next];
                found = dfs(next, visited, result, found);
            }
        }
        return found;
    }

    public void printConflicts() {
        boolean any = false;
        for (int i = 0; i < count; i++) {
            for (int j = i + 1; j < count; j++) {
                if (conflict[i][j]) {
                    System.out.println("  CLASH: " + courses[i] + "  <->  " + courses[j]);
                    any = true;
                }
            }
        }
        if (!any) System.out.println("  No timetable conflicts.");
    }

    public void printCourses() {
        if (count == 0) System.out.println("  (no courses)");
        for (int i = 0; i < count; i++) System.out.println("  " + courses[i]);
    }

    public boolean hasCourse(String code) {
        return indexOf(code) != -1;
    }

    private int indexOf(String code) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getCode().equalsIgnoreCase(code)) return i;
        }
        return -1;
    }
}
