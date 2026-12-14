/**
 * Problem Description:
 * Sorting Algorithms in Decreasing (Descending) Order.
 * Implements three elementary sorting algorithms (Bubble Sort, Selection Sort, and
 * Insertion Sort) to arrange array elements from largest to smallest.
 *
 * Algorithms / Approaches:
 * 1. Bubble Sort (Decreasing):
 *    - Repeatedly compare adjacent elements and swap them if arr[j] < arr[j + 1].
 *    - Pushes the smallest remaining element to the end on each pass.
 *    - Time Complexity: O(n^2), Space Complexity: O(1).
 *
 * 2. Selection Sort (Decreasing):
 *    - Find the maximum element in the unsorted portion of the array.
 *    - Swap it with the current position at the front of the unsorted portion.
 *    - Time Complexity: O(n^2), Space Complexity: O(1).
 *
 * 3. Insertion Sort (Decreasing):
 *    - Pick each element and insert it into its correct position in the sorted prefix by shifting smaller elements to the right.
 *    - Time Complexity: O(n^2), Space Complexity: O(1).
 */
public class DecreasingOrderSort {

    public static void bubble(int arr[]) { // bubble sort decreasing order
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void printarr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void selection(int arr[]) { // selection sort decreasing order
        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[min] < arr[j]) {
                    min = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
    }

    public static void insertionsort(int arr[]) {
        for (int i = 1; i < arr.length; i++) {
            int current = arr[i];
            int previous = i - 1;

            while (previous >= 0 && arr[previous] < current) {
                arr[previous + 1] = arr[previous];
                previous--;
            }

            arr[previous + 1] = current;
        }
    }

    public static void main(String args[]) {
        int arr[] = {2, 8, 5, 1, 3, 6};
        insertionsort(arr);
        printarr(arr);
    }
}
