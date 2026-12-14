/**
 * Problem Description:
 * Reverse an Array In-Place.
 * Given an array of integers, reverse the order of its elements without allocating
 * an additional array.
 *
 * Algorithm / Approach (Two Pointers):
 * 1. Set two pointers: `firstnum = 0` (start) and `lastnum = num.length - 1` (end).
 * 2. While `firstnum < lastnum`:
 *    a. Swap the elements at `firstnum` and `lastnum` using a temporary variable `temp`.
 *    b. Move pointers inward: `firstnum++` and `lastnum--`.
 * 3. The array is updated directly in memory.
 *
 * Time Complexity: O(n) - Traverses n / 2 elements.
 * Space Complexity: O(1) - Performed in-place with constant memory.
 */
public class ReverseArray {

    // Reverse of Array
    public static void Reverse(int num[]) {
        int firstnum = 0;
        int lastnum = num.length - 1;

        while (firstnum < lastnum) {
            int temp = num[lastnum];
            num[lastnum] = num[firstnum];
            num[firstnum] = temp;

            firstnum++;
            lastnum--;
        }
    }

    public static void main(String args[]) {
        int num[] = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20};

        Reverse(num);
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");
        }
        System.out.println();
    }
}
