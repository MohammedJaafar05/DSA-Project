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

import java.util.Scanner;

/** Console menu. Every unfinished feature throws UnsupportedOperationException, caught in run(). */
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

    // Search and sort (Person 4) - own copy so it works before Person 2 is done
    private static final Resource[] sampleResources = {
        new Resource("R101", "Study Room A", "Study Room", 6, Buildings.LIBRARY),
        new Resource("L201", "Robotics Lab", "Lab", 25, Buildings.ENGINEERING),
        new Resource("H301", "Main Lecture Hall", "Lecture Hall", 150, Buildings.BUSINESS),
        new Resource("L202", "Chemistry Lab", "Lab", 30, Buildings.SCIENCE),
        new Resource("M401", "Meeting Room", "Meeting Room", 12, Buildings.ADMIN),
    };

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
                case 1: run(Main::navigate); break;
                case 2: run(Main::searchResources); break;
                case 3: run(Main::bookRoom); break;
                case 4: run(Main::courseScheduler); break;
                case 5: run(Main::searchAndSort); break;
                case 0: System.out.println("Goodbye!"); return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    /** Runs a menu feature; unfinished features print a message instead of crashing. */
    private static void run(Runnable feature) {
        try {
            feature.run();
        } catch (UnsupportedOperationException e) {
            System.out.println("Not implemented yet");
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
            graph = g; // only cache once fully built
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
                    System.out.println("Route: " + String.join(" -> ", path)
                            + " (" + finder.shortestDistance(from, to) + " m)");
                    history.push(from + " -> " + to);
                }
                break;
            }
            case 3:
                history.print();
                break;
            case 4:
                System.out.println("Removed: " + history.pop());
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    // ---------------- 2. Resources ----------------
    private static void searchResources() {
        if (manager == null) {
            ResourceManager m = new ResourceManager();
            m.loadSampleData();
            manager = m;
        }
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
        System.out.println("1. New request  2. Process next request  3. Serve top-priority booking  4. Show waiting list");
        switch (readInt("Choose: ")) {
            case 1: {
                String name = readLine("Your name: ");
                String resourceId = readLine("Resource id: ");
                String slot = readLine("Time slot (e.g. Mon 10-12): ");
                int priority = readInt("Priority (1=student, 2=final-year, 3=staff): ");
                // TODO (after Person 2 + Person 3 are done): handle fully booked rooms (brief: waiting lists).
                //   Resource r = manager.findById(resourceId);  (manager may be null - load it like in searchResources())
                //   if r == null        -> print "No such resource" and stop
                //   if r.isAvailable()  -> queue the request, then manager.setAvailability(resourceId, false)
                //   else (fully booked) -> waiting.add(booking) and tell the user they are on the waiting list
                requests.enqueue(new Booking(nextBookingId++, name, resourceId, slot, priority));
                System.out.println("Request queued.");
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
                Booking b = approved.extractMax();
                System.out.println(b == null ? "Nothing to serve." : "Served: " + b);
                break;
            }
            case 4:
                waiting.print();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    // ---------------- 4. Scheduler ----------------
    private static void courseScheduler() {
        ConflictDetector detector = new ConflictDetector();
        detector.addCourse(new Course("IT7011", "Data Structures", "Mon", 9, 11));
        detector.addCourse(new Course("IT7020", "Databases", "Mon", 10, 12));
        detector.addCourse(new Course("IT7030", "Networks", "Mon", 11, 13));
        detector.addCourse(new Course("IT7040", "Software Eng", "Tue", 9, 11));
        detector.buildConflictGraph();
        detector.printConflicts();
        String code = readLine("Course code to check (BFS/DFS): ");
        System.out.println("BFS:");
        printAll(detector.bfsConflicts(code));
        System.out.println("DFS:");
        printAll(detector.dfsConflicts(code));
    }

    // ---------------- 5. Search and sort ----------------
    private static void searchAndSort() {
        Resource[] list = sampleResources.clone();
        System.out.println("1. Linear search by name  2. Binary search by capacity  3. Sort by capacity"
                + "  4. Sort by availability  5. Sort by popularity");
        switch (readInt("Choose: ")) {
            case 1: {
                Resource r = ResourceSearch.linearSearchByName(list, readLine("Name contains: "));
                System.out.println(r == null ? "Not found." : r);
                break;
            }
            case 2: {
                ResourceSorter.sortByCapacity(list);
                int i = ResourceSearch.binarySearchByCapacity(list, readInt("Capacity: "));
                System.out.println(i < 0 ? "Not found." : list[i].toString());
                break;
            }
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

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return in.hasNextLine() ? in.nextLine().trim() : "";
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!in.hasNextLine()) return 0; // end of input -> exit
            String s = in.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
