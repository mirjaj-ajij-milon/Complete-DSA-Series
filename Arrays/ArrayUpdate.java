/**
 * Problem Description:
 * Passing Arrays as Arguments (Pass-by-Reference in Java).
 * Demonstrates how arrays in Java are passed by reference to methods. Modifying
 * array
 * elements inside a function directly updates the original array in the caller.
 *
 * Algorithm / Approach:
 * 1. Pass the array reference `marks` to the `Update` method.
 * 2. Traverse the array and increment each element by 1 in-place.
 * 3. In the `main` method, print the array to observe the updated values.
 *
 * Time Complexity: O(n) - Single traversal of the array of length n.
 * Space Complexity: O(1) - In-place modification, no extra space used.
 */
public class ArrayUpdate {

    public static void Update(int marks[]) {
        for (int i = 0; i < marks.length; i++) {
            marks[i] = marks[i] + 1;
        }
    }

    public static void main(String args[]) {
        int marks[] = { 98, 95, 97 };
        Update(marks);

        for (int i = 0; i < marks.length; i++) {
            System.out.print(" marks is : " + marks[i]);
        }
        System.out.println();
    }
}
