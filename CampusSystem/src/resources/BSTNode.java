package resources;

import shared.Resource;

// A BST node for each category 
public class BSTNode {
    String category;
    Resource[] resources = new Resource[4];
    int count = 0;
    BSTNode left, right;

    public BSTNode(String category) {
        this.category = category;
    }

    // Add a resource to this category and grow if its full
    public void addResource(Resource r) {
    if (count == resources.length) {
        Resource[] bigger = new Resource[resources.length * 2];
        for (int i = 0; i < count; i++) {
            bigger[i] = resources[i];
        }
        resources = bigger;
    }

    resources[count] = r;
    count++;
    }
}
