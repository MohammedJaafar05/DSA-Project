package navigation;

/** Array-based stack of past routes (most recent on top). */
public class NavigationHistory {
    private String[] items = new String[10];
    private int top = 0; // number of items

    public void push(String entry) {
        // TODO Person 1: grow array if full, items[top++] = entry
        throw new UnsupportedOperationException("TODO");
    }

    /** Removes and returns the most recent entry, or null if empty. */
    public String pop() {
        // TODO Person 1
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns the most recent entry without removing it, or null if empty. */
    public String peek() {
        // TODO Person 1
        throw new UnsupportedOperationException("TODO");
    }

    public boolean isEmpty() { return top == 0; }
    public int size() { return top; }

    /** Prints history from most recent to oldest. */
    public void print() {
        // TODO Person 1
        throw new UnsupportedOperationException("TODO");
    }
}
