package booking;

/** Circular-array FIFO queue of incoming booking requests. */
public class RequestQueue {
    private Booking[] items = new Booking[16];
    private int front = 0;
    private int count = 0;

    public void enqueue(Booking b) {
        // TODO Person 3: grow if full, items[(front + count) % items.length] = b
        throw new UnsupportedOperationException("TODO");
    }

    /** Removes and returns the oldest request, or null if empty. */
    public Booking dequeue() {
        // TODO Person 3
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns the oldest request without removing it, or null if empty. */
    public Booking peek() {
        // TODO Person 3
        throw new UnsupportedOperationException("TODO");
    }

    public boolean isEmpty() { return count == 0; }
    public int size() { return count; }
}
