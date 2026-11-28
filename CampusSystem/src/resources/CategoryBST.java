package resources;

import shared.Resource;

/** Binary search tree keyed by category name (alphabetical, case-insensitive). */
public class CategoryBST {
    private BSTNode root;

    /** Adds a resource under its type; creates the category node if missing. */
    public void insert(Resource r) {
        // TODO Person 2: walk the tree comparing r.getType() with node.category (compareToIgnoreCase)
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns all resources of a category, or an empty array if none. */
    public Resource[] findByCategory(String category) {
        // TODO Person 2
        throw new UnsupportedOperationException("TODO");
    }

    /** Prints categories in alphabetical order (in-order traversal) with their counts. */
    public void printInOrder() {
        // TODO Person 2
        throw new UnsupportedOperationException("TODO");
    }
}
