package Main;

import booking.Booking;
import booking.BookingHeap;
import booking.RequestQueue;
import booking.WaitingList;
import navigation.CampusGraph;
import navigation.NavigationHistory;
import navigation.PathFinder;
import resources.ResourceManager;
import scheduler.ConflictDetector;
import scheduler.Course;
import searchsort.ResourceSearch;
import searchsort.ResourceSorter;
import shared.Buildings;
import shared.Resource;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);

    // Navigation (Person 1)
    private static CampusGraph graph;
    private static final NavigationHistory history = new NavigationHistory();

    // Resources (Person 2)
    private static ResourceManager manager;

    // Booking (Person 3)
    private static final RequestQueue requests = new RequestQueue();
    private static final BookingHeap approved = new BookingHeap();
    private static final WaitingList waiting = new WaitingList();
    private static int nextBookingId = 1;
    private static Booking[] confirmed = new Booking[16]; 
    private static int confirmedCount = 0;
    private static final String[] DAYS = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
    private static final String[] SLOTS = {"08:00-10:00", "10:00-12:00", "12:00-14:00", "14:00-16:00", "16:00-18:00"};
    private static final String[] PRIORITIES = {"Student", "Final-year student", "Staff"};

    // Course scheduler (Person 4) 
    private static ConflictDetector scheduler;
    private static final String[] START_TIMES = {"08:00", "09:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00", "16:00", "17:00"};
    private static final String[] LENGTHS = {"1 hour", "2 hours", "3 hours"};
    private static final int CAMPUS_CLOSES = 18; // last time is 18:00

    public static void main(String[] args) {
        while (true) {
            System.out.println();
            System.out.println("=== Smart Campus Navigation & Resource Management ===");
            System.out.println("1. Navigate");
            System.out.println("2. Search resources");
            System.out.println("3. Book a room");
            System.out.println("4. Course scheduler");
            System.out.println("5. Search and sort");
            System.out.println("0. Exit");
            switch (readInt("Choose: ")) {
                case 1: navigate(); break;
                case 2: searchResources(); break;
                case 3: bookRoom(); break;
                case 4: courseScheduler(); break;
                case 5: searchAndSort(); break;
                case 0: System.out.println("Goodbye!"); return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // ---------------- 1. Navigation ----------------
    private static void navigate() {
        if (graph == null) {
            CampusGraph g = new CampusGraph(Buildings.ALL.length);
            for (String b : Buildings.ALL) g.addBuilding(b);
            g.addPath(Buildings.LIBRARY, Buildings.CAFETERIA, 120);
            g.addPath(Buildings.LIBRARY, Buildings.ENGINEERING, 300);
            g.addPath(Buildings.CAFETERIA, Buildings.SCIENCE, 200);
            g.addPath(Buildings.CAFETERIA, Buildings.BUSINESS, 250);
            g.addPath(Buildings.ENGINEERING, Buildings.SCIENCE, 150);
            g.addPath(Buildings.BUSINESS, Buildings.ADMIN, 100);
            g.addPath(Buildings.SCIENCE, Buildings.ADMIN, 350);
            graph = g;
        }
        System.out.println("1. Show map  2. Shortest path  3. Show history  4. Undo last route");
        switch (readInt("Choose: ")) {
            case 1:
                graph.printMap();
                break;
            case 2: {
                String from = readLine("From building: ");
                String to = readLine("To building: ");
                PathFinder finder = new PathFinder(graph);
                String[] path = finder.shortestPath(from, to);
                if (path == null) {
                    System.out.println("No route found.");
                } else {
                    String route = String.join(" -> ", path);
                    System.out.println("Route: " + route + " (" + finder.shortestDistance(from, to) + " m)");
                    history.push(route);
                }
                break;
            }
            case 3:
                history.print();
                break;
            case 4:
                String removed = history.pop();
                System.out.println(removed == null ? "No history to undo." : "Removed: " + removed);
                break;
            default:
                System.out.println("Invalid choice , Make sure its a number from 1 to 4.");
        }
    }

    // ---------------- 2. Resources ----------------
    private static ResourceManager loadManager() {
        if (manager == null) {
            ResourceManager m = new ResourceManager();
            m.loadSampleData();
            manager = m;
        }
        return manager;
    }

    private static void searchResources() {
        loadManager();
        System.out.println("1. Find by id  2. Find by category  3. List categories  4. List all");
        switch (readInt("Choose: ")) {
            case 1: {
                Resource r = manager.findById(readLine("Resource id: "));
                System.out.println(r == null ? "Not found." : r);
                break;
            }
            case 2:
                printAll(manager.findByCategory(readLine("Category: ")));
                break;
            case 3:
                manager.printCategories();
                break;
            case 4:
                printAll(manager.getAll());
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    // ---------------- 3. Booking ----------------
    private static void bookRoom() {
        System.out.println("1. New request  2. Process next request  3. Serve all bookings (by priority)  4. Show waiting list  5. Show confirmed bookings  6. Cancel booking");
        switch (readInt("Choose: ")) {
            case 1: {
                String name = readLine("Your name: ");
                Resource r = loadManager().findById(readLine("Resource id: "));
                if (r == null) {
                    System.out.println("No resource has that id.");
                    break;
                }
                String day = DAYS[readChoice("Day", DAYS) - 1];
                String slot = day + " " + SLOTS[readChoice("Time slot", SLOTS) - 1];
                int priority = readChoice("Priority", PRIORITIES);
                Booking b = new Booking(nextBookingId++, name, r.getId(), slot, priority);
                requests.enqueue(b);
                System.out.println("Request queued: " + b);
                if (isTaken(r.getId(), slot)) {
                    System.out.println("Note: this slot is already booked, so it will go to the waiting list when served.");
                }
                break;
            }
            case 2: {
                Booking b = requests.dequeue();
                if (b == null) {
                    System.out.println("No pending requests.");
                } else {
                    approved.insert(b);
                    System.out.println("Moved to priority queue: " + b);
                }
                break;
            }
            case 3: {
                while (!requests.isEmpty()) approved.insert(requests.dequeue());
                if (approved.isEmpty()) System.out.println("Nothing to serve.");
                while (!approved.isEmpty()) {
                    Booking b = approved.extractMax();
                    if (isTaken(b.getResourceId(), b.getTimeSlot())) {
                        waiting.add(b);
                        System.out.println("Slot already booked, added to waiting list: " + b);
                    } else {
                        confirm(b);
                        System.out.println("Confirmed: " + b);
                    }
                }
                break;
            }
            case 4:
                waiting.print();
                break;
            case 5:
                if (confirmedCount == 0) System.out.println("(no confirmed bookings)");
                for (int i = 0; i < confirmedCount; i++) 
                    System.out.println("  " + confirmed[i]);
                break;
            case 6:
                cancelBooking(readInt("Booking id to cancel: "));
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static boolean isTaken(String resourceId, String slot) {
        for (int i = 0; i < confirmedCount; i++) {
            if (confirmed[i].getResourceId().equals(resourceId) && confirmed[i].getTimeSlot().equals(slot)) return true;
        }
        return false;
    }

    private static boolean hasBookings(String resourceId) {
        for (int i = 0; i < confirmedCount; i++) {
            if (confirmed[i].getResourceId().equals(resourceId)) return true;
        }
        return false;
    }

    private static void confirm(Booking b) {
        if (confirmedCount == confirmed.length) confirmed = Arrays.copyOf(confirmed, confirmed.length * 2);
        confirmed[confirmedCount++] = b;
        manager.setAvailability(b.getResourceId(), false);
    }

    private static void cancelBooking(int id) {
        int idx = -1;
        for (int i = 0; i < confirmedCount; i++) 
            if (confirmed[i].getId() == id) idx = i;
        if (idx < 0) {
            System.out.println(waiting.remove(id) ? "Removed from waiting list." : "No such booking.");
            return;
        }
        Booking cancelled = confirmed[idx];
        confirmed[idx] = confirmed[--confirmedCount]; 
        confirmed[confirmedCount] = null;
        System.out.println("Cancelled: " + cancelled);

        Booking next = waiting.nextFor(cancelled.getResourceId(), cancelled.getTimeSlot());
        if (next != null) {
            confirm(next);
            System.out.println("Slot given to next on the waiting list: " + next);
        } else if (!hasBookings(cancelled.getResourceId())) {
            manager.setAvailability(cancelled.getResourceId(), true);
        }
    }

    // ---------------- 4. Scheduler ----------------
    private static void courseScheduler() {
        if (scheduler == null) {
            // Sample timetable in place , you can also add courses .
            ConflictDetector d = new ConflictDetector();
            d.addCourse(new Course("IT7011", "Data Structures", "Mon", 9, 11));
            d.addCourse(new Course("IT7020", "Databases", "Mon", 10, 12));
            d.addCourse(new Course("IT7050", "Discrete Maths", "Mon", 8, 10));
            d.addCourse(new Course("IT7030", "Networks", "Mon", 11, 13));
            d.addCourse(new Course("IT7040", "Software Eng", "Tue", 9, 11));
            scheduler = d;
        }
        System.out.println("1. Show timetable and clashes  2. Add a course  3. Check a course (BFS/DFS)");
        switch (readInt("Choose: ")) {
            case 1:
                System.out.println("Courses:");
                scheduler.printCourses();
                System.out.println("Clashes:");
                scheduler.buildConflictGraph();
                scheduler.printConflicts();
                break;
            case 2:
                addCourse();
                break;
            case 3: {
                String code = readLine("Course code to check: ");
                if (!scheduler.hasCourse(code)) {
                    System.out.println("No such course Exists , Please make sure the code is correct .");
                    break;
                }
                scheduler.buildConflictGraph();
                System.out.println("Courses connected to " + code + " through clashes:");
                System.out.println("BFS (nearest clashes first):");
                printAll(scheduler.bfsConflicts(code));
                System.out.println("DFS (follows one chain as deep as it goes):");
                printAll(scheduler.dfsConflicts(code));
                break;
            }
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void addCourse() {
        String code = readLine("Course code: ");
        if (code.isEmpty() || scheduler.hasCourse(code)) {
            System.out.println(code.isEmpty() ? "Course code cannot be empty." : "A course with that code already exists.");
            return;
        }
        String name = readLine("Course name: ");
        String day = DAYS[readChoice("Day", DAYS) - 1];
        int start = 8 + readChoice("Start time", START_TIMES) - 1; 
        int end = start + readChoice("Length", LENGTHS);
        if (end > CAMPUS_CLOSES) {
            System.out.println("Course must end by " + CAMPUS_CLOSES + ":00. Not added.");
            return;
        }
        Course c = new Course(code, name, day, start, end);
        scheduler.addCourse(c);
        System.out.println("Added: " + c);

        scheduler.buildConflictGraph();
        Course[] connected = scheduler.bfsConflicts(code);
        boolean any = false;
        for (Course other : connected) {
            if (c.overlapsWith(other)) {
                System.out.println("  Clashes with: " + other);
                any = true;
            }
        }
        if (!any) System.out.println("  No clashes.");
    }

    // ---------------- 5. Search and sort ----------------
    private static void searchAndSort() {
        Resource[] list = loadManager().getAll();
        System.out.println("1. Linear search by name  2. Binary search by capacity  3. Sort by capacity  4. Sort by availability  5. Sort by popularity");
        switch (readInt("Choose: ")) {
            case 1:
                printAll(ResourceSearch.linearSearchByName(list, readLine("Name contains: ")));
                break;
            case 2:
                ResourceSorter.sortByCapacity(list); 
                printAll(ResourceSearch.binarySearchByCapacity(list, readInt("Minimum capacity: ")));
                break;
            case 3: ResourceSorter.sortByCapacity(list); printAll(list); break;
            case 4: ResourceSorter.sortByAvailability(list); printAll(list); break;
            case 5: ResourceSorter.sortByPopularity(list); printAll(list); break;
            default: System.out.println("Invalid choice.");
        }
    }

    // ---------------- helpers ----------------
    private static void printAll(Object[] items) {
        if (items == null || items.length == 0) {
            System.out.println("(none)");
            return;
        }
        for (Object o : items) System.out.println("  " + o);
    }
    
    //use to read input and remove spaces
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return in.hasNextLine() ? in.nextLine().trim() : "";
    }

    //use when you have multiple choices and need a int value as return
    private static int readChoice(String title, String[] options) {
        System.out.println(title + ":");
        for (int i = 0; i < options.length; i++) System.out.println("  " + (i + 1) + ". " + options[i]);
        while (true) {
            int choice = readInt(title + " (1-" + options.length + "): ");
            if (choice >= 1 && choice <= options.length) return choice;
            if (inputEnded) return 1; 
            System.out.println("Please choose a number from 1 to " + options.length + ".");
        }
    }

    private static boolean inputEnded = false;

    //dont change
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt); 
            if (!in.hasNextLine()) {
                inputEnded = true;
                return 0;
            }
            String s = in.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
