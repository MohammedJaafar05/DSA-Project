package navigation;

import java.util.Arrays;

/** Array-based stack of past routes (most recent on top). */
public class NavigationHistory {
    private String[] items = new String[10];
    private int top = 0; // number of items

    public void push(String entry) {
        if (top == items.length) items = Arrays.copyOf(items, items.length * 2);
        items[top++] = entry;
    }

    /** Removes and returns the most recent entry, or null if empty. */
    public String pop() {
        if (top == 0) return null;
        String entry = items[--top];
        items[top] = null;
        return entry;
    }

    /** Returns the most recent entry without removing it, or null if empty. */
    public String peek() {
        return top == 0 ? null : items[top - 1];
    }

    public boolean isEmpty() { return top == 0; }
    public int size() { return top; }

    /** Prints history from most recent to oldest. */
    public void print() {
        if (top == 0) {
            System.out.println("(no history)");
            return;
        }
        for (int i = top - 1; i >= 0; i--) System.out.println("  " + items[i]);
    }
}
