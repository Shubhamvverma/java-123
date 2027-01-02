/**
 * Binary Search (LeetCode 704)
 *
 * Problem: Given a sorted array nums and a target, return the index of
 * target if it exists, otherwise return -1. Must run in O(log n).
 *
 * Core idea:
 * Keep a search window [left, right]. Look at the middle element:
 *  - if it equals target, we are done
 *  - if it is smaller than target, target can only be in the right half
 *  - if it is larger than target, target can only be in the left half
 * Each step throws away half the array, so the window shrinks fast.
 *
 * Two details worth remembering for interviews:
 *  1. mid = left + (right - left) / 2  instead of (left + right) / 2,
 *     because left + right can overflow int for very large arrays.
 *  2. Loop condition is left <= right (not <), because when left == right
 *     there is still one element left to check.
 *
 * Time:  O(log n) - half the array is discarded every step
 * Space: O(1)     - only three index variables
 */
public class BinarySearch {

    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2; // overflow-safe midpoint

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;  // target is in the right half
            } else {
                right = mid - 1; // target is in the left half
            }
        }

        return -1; // window empty -> target not present
    }

    public static void main(String[] args) {
        int[] nums = {-1, 0, 3, 5, 9, 12};

        System.out.println(search(nums, 9));  // 4
        System.out.println(search(nums, 2));  // -1
        System.out.println(search(nums, -1)); // 0  (first element)
        System.out.println(search(nums, 12)); // 5  (last element)
    }
}
