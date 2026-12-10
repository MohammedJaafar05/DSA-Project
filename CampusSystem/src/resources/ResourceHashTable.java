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
        int h = 0;
        for (int i = 0; i < key.length(); i++) {
            h = h * 31 + key.charAt(i);
        }
        return (h & 0x7fffffff) % buckets.length;
    }

    /** Inserts or replaces a resource by its id. */
    public void put(Resource r) {
        String key = r.getId();
        int index = hash(key);

        for (Node n = buckets[index]; n != null; n = n.next) {
            if (n.key.equals(key)) {
                n.value = r;
                return;
            }
        }

        buckets[index] = new Node(key, r, buckets[index]);
        size++;

        if ((double) size / buckets.length > 0.75) {
            resize();
        }
    }
    
        /** Doubles the bucket array and re-inserts every node. */
    private void resize() {
        Node[] old = buckets;
        buckets = new Node[old.length * 2];

        for (int i = 0; i < old.length; i++) {
            Node n = old[i];
            while (n != null) {
                Node next = n.next;
                int index = hash(n.key);
                n.next = buckets[index];
                buckets[index] = n;
                n = next;
            }
        }
    }

    /** Returns the resource with this id, or null. */
    public Resource get(String id) {
        int index = hash(id);
        for (Node n = buckets[index]; n != null; n = n.next) {
            if (n.key.equals(id)) {
                return n.value;
            }
        }
        return null;
    }

    /** Removes and returns the resource with this id, or null. */
    public Resource remove(String id) {
        int index = hash(id);
        Node prev = null;
        Node curr = buckets[index];

        while (curr != null) {
            if (curr.key.equals(id)) {
                if (prev == null) {
                    buckets[index] = curr.next;
                } else {
                    prev.next = curr.next;
                }
                size--;
                return curr.value;
            }
            prev = curr;
            curr = curr.next;
        }
        return null;
    }

    public boolean contains(String id) { return get(id) != null; }
    public int size() { return size; }

    /** Returns all stored resources as an array. */
    public Resource[] toArray() {
        Resource[] result = new Resource[size];
        int k = 0;
        for (int i = 0; i < buckets.length; i++) {
            for (Node n = buckets[i]; n != null; n = n.next) {
                result[k++] = n.value;
            }
        }
        return result;
    }
}
