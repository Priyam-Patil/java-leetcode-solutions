
import java.util.*;

class RandomizedSet {
    List<Integer> list; // Stores elements
    HashMap<Integer, Integer> map; // Stores element -> index
    Random rd = new Random();

    public RandomizedSet() {
        list = new ArrayList<>();
        map = new HashMap<>();
    }

    public boolean insert(int val) {
        // Duplicate element not allowed
        if (map.containsKey(val)) {
            return false;
        }

        map.put(val, list.size()); // Store element and index
        list.add(val); // Add at the end
        return true;
    }

    public boolean remove(int val) {
        // Check if element exists
        if (!map.containsKey(val)) {
            return false;
        }

        int pos = map.get(val); // Get index of element

        // If element is not at the last index
        if (pos != list.size() - 1) {
            int lastEle = list.get(list.size() - 1);

            list.set(pos, lastEle); // Replace without shifting
            map.put(lastEle, pos); // Update lastEle's index
        }

        map.remove(val); // Remove key from map
        list.remove(list.size() - 1); // Delete last element in O(1)

        return true;
    }

    public int getRandom() {
        // Generate random index from 0 to size - 1
        int randomIdx = rd.nextInt(list.size());

        return list.get(randomIdx); // Return random element
    }
}