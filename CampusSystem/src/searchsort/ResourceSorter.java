package searchsort;

import shared.Resource;

public class ResourceSorter {
    private static final int CAPACITY = 0, AVAILABILITY = 1, POPULARITY = 2;

    // Ascending capacity.
    public static void sortByCapacity(Resource[] list) {
        mergeSort(list, 0, list.length - 1, CAPACITY);
    }

    // Available resources first. 
    public static void sortByAvailability(Resource[] list) {
        mergeSort(list, 0, list.length - 1, AVAILABILITY);
    }

    // Most popular first. 
    public static void sortByPopularity(Resource[] list) {
        mergeSort(list, 0, list.length - 1, POPULARITY);
    }

    // Negative if a should come before b for the given mode.
    private static int compare(Resource a, Resource b, int mode) {
        switch (mode) {
            case CAPACITY:
                return Integer.compare(a.getCapacity(), b.getCapacity());
            case AVAILABILITY: // true before false
                return Boolean.compare(b.isAvailable(), a.isAvailable());
            default: // popularity , highest first
                return Integer.compare(b.getPopularity(), a.getPopularity());
        }
    }

    private static void mergeSort(Resource[] list, int left, int right, int mode) {
        if (left >= right) return; 
        int mid = left + (right - left) / 2;
        mergeSort(list, left, mid, mode);
        mergeSort(list, mid + 1, right, mode);
        merge(list, left, mid, right, mode);
    }

    private static void merge(Resource[] list, int left, int mid, int right, int mode) {
        Resource[] leftHalf = new Resource[mid - left + 1];
        Resource[] rightHalf = new Resource[right - mid];
        for (int i = 0; i < leftHalf.length; i++) leftHalf[i] = list[left + i];
        for (int j = 0; j < rightHalf.length; j++) rightHalf[j] = list[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < leftHalf.length && j < rightHalf.length) {
            if (compare(leftHalf[i], rightHalf[j], mode) <= 0) list[k++] = leftHalf[i++];
            else list[k++] = rightHalf[j++];
        }
        while (i < leftHalf.length) list[k++] = leftHalf[i++];
        while (j < rightHalf.length) list[k++] = rightHalf[j++];
    }
}
