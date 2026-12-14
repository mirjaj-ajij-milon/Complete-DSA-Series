public class countingSort {
    public static void sorting(int arr[]) {
        // Step 1: Find the largest element
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            largest = Math.max(largest, arr[i]);
        }

        // Step 2: Create a count array
        int count[] = new int[largest + 1];  // Create count array based on largest element
        
        // Step 3: Fill the count array
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }

        // Step 4: Rebuild the original array in sorted order
        int j = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                arr[j] = i;   // Place the element at the j-th index of the original array
                j++;          // Move to the next index
                count[i]--;   // Decrease the count for that element
            }
        }
    }

    public static void printArr(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]) {
        int arr[] = {1, 4, 1, 3, 2, 4, 3, 7, 8, 4, 8, 4, 8};
        sorting(arr);  // Call the sorting method
        printArr(arr); // Print the sorted array
    }
}