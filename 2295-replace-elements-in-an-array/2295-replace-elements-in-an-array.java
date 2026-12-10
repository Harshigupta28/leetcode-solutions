import java.util.*;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store number and its index
        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Perform all operations
        for(int i = 0; i < operations.length; i++) {

            int oldVal = operations[i][0];
            int newVal = operations[i][1];

            // Find index of old value
            int index = map.get(oldVal);

            // Replace old value with new value
            nums[index] = newVal;

            // Update HashMap
            map.remove(oldVal);
            map.put(newVal, index);
        }

        return nums;
    }
}
