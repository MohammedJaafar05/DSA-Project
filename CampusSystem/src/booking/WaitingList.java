package booking;

/** Linked list of bookings waiting for a resource that is already taken. */
public class WaitingList {

    private static class Node {
        Booking booking;
        Node next;

        Node(Booking booking) { this.booking = booking; }
    }

    private Node head, tail;
    private int size;

    /** Adds a booking to the end of the waiting list. */
    public void add(Booking b) {
        // TODO Person 3
        throw new UnsupportedOperationException("TODO");
    }

    /** Removes and returns the first waiting booking for this resource, or null. */
    public Booking nextFor(String resourceId) {
        // TODO Person 3
        throw new UnsupportedOperationException("TODO");
    }

    /** Removes the booking with this id. Returns true if found. */
    public boolean remove(int bookingId) {
        // TODO Person 3
        throw new UnsupportedOperationException("TODO");
    }

    public int size() { return size; }

    public void print() {
        // TODO Person 3
        throw new UnsupportedOperationException("TODO");
    }
}
