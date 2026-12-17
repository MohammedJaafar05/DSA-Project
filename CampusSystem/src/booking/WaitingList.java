package booking;

public class WaitingList {

    private static class Node {
        Booking booking;
        Node next;

        Node(Booking booking) { this.booking = booking; }
    }

    private Node head, tail;
    private int size;

    // adds a booking to the end of the waiting list. 
    public void add(Booking b) {
        Node node = new Node(b);
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    // removes and returns the first booking waiting for this resource at this time slot, or null. 
    public Booking nextFor(String resourceId, String timeSlot) {
        for (Node n = head; n != null; n = n.next) {
            if (n.booking.getResourceId().equalsIgnoreCase(resourceId) && n.booking.getTimeSlot().equals(timeSlot)) {
                unlink(n);
                return n.booking;
            }
        }
        return null;
    }

    // removes the booking with this id. Returns true if found. 
    public boolean remove(int bookingId) {
        for (Node n = head; n != null; n = n.next) {
            if (n.booking.getId() == bookingId) {
                unlink(n);
                return true;
            }
        }
        return false;
    }

    public int size() { return size; }

    public void print() {
        if (head == null) {
            System.out.println("(waiting list is empty)");
            return;
        }
        for (Node n = head; n != null; n = n.next) System.out.println("  " + n.booking);
    }

    // Removes a node that is in the list ( stop at the one before it).
    private void unlink(Node target) {
        if (head == target) {
            head = target.next;
        } else {
            Node prev = head;
            while (prev.next != target) 
                prev = prev.next;
            prev.next = target.next;
            if (tail == target) tail = prev;
        }
        if (head == null) tail = null;
        size--;
    }
}
