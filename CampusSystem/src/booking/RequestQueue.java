package booking;

public class RequestQueue {
    private Booking[] items = new Booking[16];
    private int front = 0;
    private int count = 0;

    //adds to the back.
    public void enqueue(Booking b) {
        if (count == items.length) {
            Booking[] bigger = new Booking[items.length * 2]; // doubles the length when we hit the limit
            for (int i = 0; i < count; i++) 
                bigger[i] = items[(front + i) % items.length];
            items = bigger;
            front = 0;
        }
        items[(front + count) % items.length] = b;
        count++;
    }

    //removes and returns the oldest request, or null if it is empty. 
    public Booking dequeue() {
        if (count == 0) return null;
        Booking b = items[front];
        items[front] = null;
        front = (front + 1) % items.length;
        count--;
        return b;
    }

    // returns the oldest request without removing it, or null if it is empty
    public Booking peek() {
        return count == 0 ? null : items[front];
    }

    public boolean isEmpty() { return count == 0; }
    public int size() { return count; }
}
