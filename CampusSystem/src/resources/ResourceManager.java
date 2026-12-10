package resources;

import shared.Buildings;
import shared.Resource;

/** Facade over the hash table (lookup by id) and the BST (lookup by category). */
public class ResourceManager {
    private final ResourceHashTable byId = new ResourceHashTable(31);
    private final CategoryBST byCategory = new CategoryBST();

    /** Adds a resource to both structures. */
    public void addResource(Resource r) {
        if (byId.contains(r.getId())) {     // Ignore duplicate ids
            return;
        }
        byId.put(r);
        byCategory.insert(r);
    }

    /** Returns the resource with this id, or null. */
    public Resource findById(String id) {
        Resource r = byId.get(id);
        if (r != null) {
            r.increasePopularity();
        }
        return r;
    }

    public Resource[] findByCategory(String category) {
        return byCategory.findByCategory(category);
    }

    /** Marks a resource available/unavailable. Returns false if the id is unknown. */
    public boolean setAvailability(String id, boolean available) {
        Resource r = byId.get(id);   // we use get instead of findById so that popularity isn't affected
        if (r == null) {
            return false;
        }
        r.setAvailable(available);
        return true;
    }

    public Resource[] getAll() {
        return byId.toArray();
    }

    public void printCategories() {
        byCategory.printInOrder();
    }

    /** Demo data. Works as soon as addResource() is implemented. */
    public void loadSampleData() {
        addResource(new Resource("R101", "Study Room A", "Study Room", 6, Buildings.LIBRARY));
        addResource(new Resource("R102", "Study Room B", "Study Room", 4, Buildings.LIBRARY));
        addResource(new Resource("L201", "Robotics Lab", "Lab", 25, Buildings.ENGINEERING));
        addResource(new Resource("L202", "Chemistry Lab", "Lab", 30, Buildings.SCIENCE));
        addResource(new Resource("H301", "Main Lecture Hall", "Lecture Hall", 150, Buildings.BUSINESS));
        addResource(new Resource("H302", "Seminar Hall", "Lecture Hall", 60, Buildings.ADMIN));
        addResource(new Resource("M401", "Meeting Room", "Meeting Room", 12, Buildings.ADMIN));
    }
}
