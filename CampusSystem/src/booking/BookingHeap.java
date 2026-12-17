package booking;

import java.util.Arrays;

public class BookingHeap {
    private Booking[] heap = new Booking[16];
    private int size = 0;

    //inserts into the heap
    public void insert(Booking b) {
        if (size == heap.length) heap = Arrays.copyOf(heap, heap.length * 2);
        heap[size] = b;
        int i = size++;
        while (i > 0 && before(heap[i], heap[(i - 1) / 2])) {
            swap(i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
    }

    //returns max priority
    public Booking extractMax() {
        if (size == 0) return null;
        Booking max = heap[0];
        heap[0] = heap[--size];
        heap[size] = null;
        int i = 0;
        while (true) {
            int left = 2 * i + 1, right = left + 1, largest = i;
            if (left < size && before(heap[left], heap[largest])) 
                largest = left;
            if (right < size && before(heap[right], heap[largest])) 
                largest = right;
            if (largest == i) break;
            swap(i, largest);
            i = largest;
        }
        return max;
    }

    //normal peek
    public Booking peek() {
        return size == 0 ? null : heap[0];
    }

    public boolean isEmpty() { return size == 0; }
    public int size() { return size; }

    private boolean before(Booking a, Booking b) {
        if (a.getPriority() != b.getPriority()) return a.getPriority() > b.getPriority();
        return a.getId() < b.getId();
    }

    private void swap(int a, int b) {
        Booking t = heap[a];
        heap[a] = heap[b];
        heap[b] = t;
    }
}
