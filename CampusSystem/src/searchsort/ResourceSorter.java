package searchsort;

import shared.Resource;

/** Merge sort on resource arrays (sorts in place). */
public class ResourceSorter {
    private static final int CAPACITY = 0, AVAILABILITY = 1, POPULARITY = 2;

    /** Ascending capacity. */
    public static void sortByCapacity(Resource[] list) {
        // TODO Person 4: mergeSort(list, 0, list.length - 1, CAPACITY)
        throw new UnsupportedOperationException("TODO");
    }

    /** Available resources first. */
    public static void sortByAvailability(Resource[] list) {
        // TODO Person 4
        throw new UnsupportedOperationException("TODO");
    }

    /** Most popular first. */
    public static void sortByPopularity(Resource[] list) {
        // TODO Person 4
        throw new UnsupportedOperationException("TODO");
    }

    /** Negative if a should come before b for the given mode. */
    private static int compare(Resource a, Resource b, int mode) {
        // TODO Person 4
        throw new UnsupportedOperationException("TODO");
    }

    private static void mergeSort(Resource[] list, int left, int right, int mode) {
        // TODO Person 4: split, recurse on both halves, merge
        throw new UnsupportedOperationException("TODO");
    }

    private static void merge(Resource[] list, int left, int mid, int right, int mode) {
        // TODO Person 4: copy halves into temp arrays, merge back using compare()
        throw new UnsupportedOperationException("TODO");
    }
}
