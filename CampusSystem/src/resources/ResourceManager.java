package resources;

import shared.Buildings;
import shared.Resource;

/** Facade over the hash table (lookup by id) and the BST (lookup by category). */
public class ResourceManager {
    private final ResourceHashTable byId = new ResourceHashTable(31);
    private final CategoryBST byCategory = new CategoryBST();

    /** Adds a resource to both structures. */
    public void addResource(Resource r) {
        // TODO Person 2
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns the resource with this id, or null. */
    public Resource findById(String id) {
        // TODO Person 2 (call increasePopularity() on a hit?)
        throw new UnsupportedOperationException("TODO");
    }

    public Resource[] findByCategory(String category) {
        // TODO Person 2
        throw new UnsupportedOperationException("TODO");
    }

    /** Marks a resource available/unavailable. Returns false if the id is unknown. */
    public boolean setAvailability(String id, boolean available) {
        // TODO Person 2
        throw new UnsupportedOperationException("TODO");
    }

    public Resource[] getAll() {
        // TODO Person 2
        throw new UnsupportedOperationException("TODO");
    }

    public void printCategories() {
        // TODO Person 2
        throw new UnsupportedOperationException("TODO");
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
