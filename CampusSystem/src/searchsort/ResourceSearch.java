package searchsort;

import java.util.Arrays;
import shared.Resource;

// Linear and binary search over resource arrays.
public class ResourceSearch {

    //lienear every resource whose name contains the text (case-insensitive). Empty array if none. 
    public static Resource[] linearSearchByName(Resource[] list, String text) {
        String target = text.toLowerCase();
        Resource[] matches = new Resource[list.length];
        int found = 0;
        for (Resource r : list) {
            if (r.getName().toLowerCase().contains(target)) matches[found++] = r;
        }
        return Arrays.copyOf(matches, found);
    }

    public static Resource[] binarySearchByCapacity(Resource[] sortedByCapacity, int capacity) {
        int low = 0, high = sortedByCapacity.length; 
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (sortedByCapacity[mid].getCapacity() < capacity) low = mid + 1; 
            else high = mid;
        }
        return Arrays.copyOfRange(sortedByCapacity, low, sortedByCapacity.length);
    }
}
