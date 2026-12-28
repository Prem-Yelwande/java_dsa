public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome to Java DSA practice!");

        // Example: iterative binary search on a sorted array (O(log n) time, O(1) space)
        int[] sorted = {2, 4, 7, 9, 15};
        int target = 9;
        int index = binarySearch(sorted, target);
        if (index >= 0) {
            System.out.println("index of " + target + " = " + index);
        } else {
            System.out.println(target + " not found in the array");
        }

        // Try a missing value
        int missing = 10;
        int missingIndex = binarySearch(sorted, missing);
        System.out.println(missing + (missingIndex >= 0 ? " found at " + missingIndex : " not found"));

        // Edge case: empty array — should return -1
        int[] empty = {};
        int emptyResult = binarySearch(empty, 5);
        System.out.println("Empty array search result: " + emptyResult + " (expected -1)");

        // Edge case: single-element array
        int[] single = {42};
        int singleHit = binarySearch(single, 42);
        int singleMiss = binarySearch(single, 7);
        System.out.println("Single-element hit: " + singleHit + " (expected 0)");
        System.out.println("Single-element miss: " + singleMiss + " (expected -1)");

        // Edge case: null array (handled safely)
        int nullResult = binarySearch(null, 1);
        System.out.println("Null array search result: " + nullResult + " (expected -1)");

        // Edge case: target below range (early exit)
        int below = binarySearch(sorted, 1);
        System.out.println("Target below range: " + below + " (expected -1)");

        // Edge case: target above range (early exit)
        int above = binarySearch(sorted, 100);
        System.out.println("Target above range: " + above + " (expected -1)");

        System.out.println("Binary search: O(log n) time, O(1) space — ideal for large sorted arrays.");
        System.out.println("Remember: input must be sorted in ascending order for correct results.");
    }

    /**
     * Iterative binary search on an ascending array.
     * Time complexity: O(log n). Space complexity: O(1).
     * Returns the index of target, or -1 when the value is absent or the array is unusable.
     *
     * Assumes the input array is sorted in ascending order and contains no duplicates.
     * Handles null or empty arrays by returning -1.
     * Mid calculation uses left + (right - left) / 2 to avoid integer overflow.
     * Edge cases covered: null, empty, missing value, single-element array, out-of-range.
     *
     * Note: For unsorted input the result is undefined. Callers must guarantee sorted order.
     * Tip: for large arrays an early bounds check (target < values[0] || target > values[last])
     * can avoid the loop entirely when the target is clearly outside the range.
     * Tip: this implementation returns the first matching index if duplicates exist,
     * but the contract assumes unique values for simplicity.
     * Performance note: the early bounds check is especially useful for very large arrays
     * or when many searches are expected to miss outside the range.
     * The early-exit path keeps average-case cost low for out-of-range queries.
     * Additional tip: always document the precondition (sorted input) near the call site.
     */
    static int binarySearch(int[] values, int target) {
        // Guard against null or empty input early to avoid NPE and unnecessary work.
        if (values == null || values.length == 0) {
            return -1;
        }

        // Optional early exit for targets outside the range (useful on large arrays).
        // This avoids entering the loop when the target cannot possibly be present.
        if (target < values[0] || target > values[values.length - 1]) {
            return -1;
        }

        int left = 0;
        int right = values.length - 1;
        while (left <= right) {
            // Overflow-safe midpoint calculation
            int mid = left + (right - left) / 2;
            if (values[mid] == target) {
                return mid;
            }
            if (values[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}
