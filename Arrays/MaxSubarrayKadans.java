/**
 * Problem Description:
 * Maximum Subarray Sum using Kadane's Algorithm (LeetCode 53).
 * Given an integer array `num`, find the contiguous subarray (containing at least one number)
 * which has the largest sum and return/print that sum.
 *
 * Algorithm / Approach (Kadane's Algorithm):
 * 1. Initialize `currsum = 0` (tracks running subarray sum) and `mxsum = Integer.MIN_VALUE` (tracks maximum sum).
 * 2. Traverse each element in the array:
 *    a. Add current element: `currsum += num[i]`.
 *    b. If `currsum < 0`, reset `currsum = 0` because carrying a negative cumulative sum
 *       will only decrease any upcoming subarray's sum.
 *    c. Update `mxsum = Math.max(currsum, mxsum)`.
 * 3. Print the maximum subarray sum found.
 *
 * Time Complexity: O(n) - Single pass through the array.
 * Space Complexity: O(1) - Constant auxiliary space.
 */
public class MaxSubarrayKadans {

    public static void kadans(int num[]) {
        int mxsum = Integer.MIN_VALUE;
        int currsum = 0;

        for (int i = 0; i < num.length; i++) {
            currsum += num[i];
            if (currsum < 0) {
                currsum = 0;
            }
            mxsum = Math.max(currsum, mxsum);
        }
        System.out.println("The max subArray sum is : " + mxsum);
    }

    public static void main(String args[]) {
        int num[] = {-2, -3, 4, -1, -2, 1, 5, -3};
        kadans(num);
    }
}
