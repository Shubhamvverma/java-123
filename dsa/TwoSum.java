import java.util.HashMap;
import java.util.Map;

/**
 * Two Sum (LeetCode #1)
 *
 * Given an array of integers nums and an integer target, return the indices
 * of the two numbers that add up to target.
 *
 * Approach: one pass with a HashMap. For each number x, we need target - x.
 * If that complement is already in the map, we found the pair. Otherwise
 * store x with its index and move on.
 *
 * Time:  O(n)  — single pass, O(1) average HashMap lookups
 * Space: O(n)  — the map holds up to n entries
 */
public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[] { seen.get(complement), i };
            }
            seen.put(nums[i], i);
        }
        return new int[] {};
    }

    public static void main(String[] args) {
        int[] result = twoSum(new int[] { 2, 7, 11, 15 }, 9);
        System.out.println(result[0] + ", " + result[1]); // 0, 1
    }
}
