/**
 * Problem Description:
 * Find the Largest and Smallest Elements in an Array.
 * Given an integer array, find the maximum element in the array and return it,
 * while also finding and printing the minimum element.
 *
 * Algorithm / Approach:
 * 1. Initialize `leargest = Integer.MIN_VALUE` (lowest possible integer) and
 *    `smallest = Integer.MAX_VALUE` (highest possible integer).
 * 2. Traverse the array to find the largest value:
 *    If `num[i] > leargest`, update `leargest = num[i]`.
 * 3. Traverse the array to find the smallest value:
 *    If `num[i] < smallest`, update `smallest = num[i]`.
 * 4. Print the smallest value and return the largest value.
 *
 * Time Complexity: O(n) - Single or two linear passes over the array.
 * Space Complexity: O(1) - Uses only constant auxiliary variables.
 */
public class LargestAndSmallest {

    public static int getLeargest(int num[]) {
        int leargest = Integer.MIN_VALUE; // find the lowest possible value
        int smallest = Integer.MAX_VALUE; // find the maximum possible value

        for (int i = 0; i < num.length; i++) {
            if (leargest < num[i]) { // compare between lowest value and element in array
                leargest = num[i];
            }
        }
        for (int i = 0; i < num.length; i++) {
            if (smallest > num[i]) { // compare between highest value and element in array
                smallest = num[i];
            }
        }

        System.out.println("The smallest number in an array is : " + smallest);
        return leargest;
    }

    public static void main(String args[]) {
        int num[] = {2, 3, 4, 8, 6, 10, 59, 10, 12};

        System.out.println("  The Leargest number in an array : " + getLeargest(num));
    }
}
