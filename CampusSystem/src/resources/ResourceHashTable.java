package resources;

import shared.Resource;

/** Hash table (separate chaining) mapping resource id -> Resource. */
public class ResourceHashTable {

    /** Chain node. */
    private static class Node {
        String key;
        Resource value;
        Node next;

        Node(String key, Resource value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node[] buckets;
    private int size;

    public ResourceHashTable(int capacity) {
        buckets = new Node[capacity];
        size = 0;
    }

    /** Bucket index for a key. */
    private int hash(String key) {
        // TODO Person 2: your own hash (e.g. polynomial over chars), non-negative, % buckets.length
        throw new UnsupportedOperationException("TODO");
    }

    /** Inserts or replaces a resource by its id. */
    public void put(Resource r) {
        // TODO Person 2 (optional: resize when size / buckets.length > 0.75)
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns the resource with this id, or null. */
    public Resource get(String id) {
        // TODO Person 2
        throw new UnsupportedOperationException("TODO");
    }

    /** Removes and returns the resource with this id, or null. */
    public Resource remove(String id) {
        // TODO Person 2
        throw new UnsupportedOperationException("TODO");
    }

    public boolean contains(String id) { return get(id) != null; }
    public int size() { return size; }

    /** Returns all stored resources as an array. */
    public Resource[] toArray() {
        // TODO Person 2
        throw new UnsupportedOperationException("TODO");
    }
}
