/**
 * Problem Description:
 * Linear Search in an Array.
 * Given an array of integers and a target `key`, find the index of the first
 * occurrence
 * of `key`. If the key does not exist in the array, return -1.
 *
 * Algorithm / Approach:
 * 1. Sequentially iterate through each element of the array from index 0 to n -
 * 1.
 * 2. Compare the current element with the target key.
 * 3. If a match is found, immediately return the current index.
 * 4. If the loop completes without finding the key, return -1.
 *
 * Time Complexity:
 * - Best Case: O(1) when key is at index 0.
 * - Worst / Average Case: O(n) when key is at the end or not present.
 * Space Complexity: O(1) - Only a few variables used, no additional memory.
 */
public class LinearSearch {

    public static int linearSearch(int numbers[], int key) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String args[]) {
        int numbers[] = { 2, 3, 5, 4, 6, 8, 10, 12, 14, 16 };
        int key = 14;
        int idx = linearSearch(numbers, key);

        if (idx == -1) {
            System.out.println("Key not found");
        } else {
            System.out.println("Key found at index: " + idx);
        }
    }
}
