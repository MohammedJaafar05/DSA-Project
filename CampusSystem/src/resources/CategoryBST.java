package resources;

import shared.Resource;

/**
 * Binary search tree keyed by category name (alphabetical, case-insensitive).
 */
public class CategoryBST {

    private BSTNode root;

    /**
     * Adds a resource under its type; creates the category node if missing.
     */
    public void insert(Resource r) {
        String category = r.getType();

        if (root == null) {
            root = new BSTNode(category);
            root.addResource(r);
            return;
        }

        BSTNode curr = root;
        while (true) {
            int cmp = category.compareToIgnoreCase(curr.category);

            if (cmp == 0) {          // category already exists
                curr.addResource(r);
                return;
            } else if (cmp < 0) {
                if (curr.left == null) {          // alphabetically before so go left
                    curr.left = new BSTNode(category);
                    curr.left.addResource(r);
                    return;
                }
                curr = curr.left;
            } else {
                if (curr.right == null) {          // alphabetically after so go right
                    curr.right = new BSTNode(category);
                    curr.right.addResource(r);
                    return;
                }
                curr = curr.right;
            }
        }
    }

    /**
     * Returns all resources of a category, or an empty array if none.
     */
    public Resource[] findByCategory(String category) {
        BSTNode curr = root;
        while (curr != null) {
            int cmp = category.compareToIgnoreCase(curr.category);

            if (cmp == 0) {
                Resource[] result = new Resource[curr.count];
                for (int i = 0; i < curr.count; i++) {
                    result[i] = curr.resources[i];
                }
                return result;
            } else if (cmp < 0) {
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
        return new Resource[0];          // if not found returns empty array
    }

    /**
     * Prints categories in alphabetical order (in-order traversal) with their
     * counts.
     */
    public void printInOrder() {
        printInOrder(root);
    }

    private void printInOrder(BSTNode node) {
        if (node == null) {
            return;
        }
        printInOrder(node.left);          // everything smaller
        System.out.println(node.category + " (" + node.count + ")");
        printInOrder(node.right);          // everything larger
    }
}
