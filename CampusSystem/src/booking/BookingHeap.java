package booking;

/** Array-based max-heap of bookings ordered by priority (priority queue). */
public class BookingHeap {
    private Booking[] heap = new Booking[16];
    private int size = 0;

    public void insert(Booking b) {
        // TODO Person 3: grow if full, place at heap[size], sift up
        throw new UnsupportedOperationException("TODO");
    }

    /** Removes and returns the highest-priority booking, or null if empty. */
    public Booking extractMax() {
        // TODO Person 3: move last element to root, sift down
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns the highest-priority booking without removing it, or null if empty. */
    public Booking peek() {
        // TODO Person 3
        throw new UnsupportedOperationException("TODO");
    }

    public boolean isEmpty() { return size == 0; }
    public int size() { return size; }
}
