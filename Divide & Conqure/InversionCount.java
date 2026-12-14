public class InversionCount {

    // Function to count inversions using Merge Sort
    public static int mergeSortAndCount(int[] arr, int left, int right) {
        int inversionCount = 0;
        
        if (left < right) {
            int mid = (left + right) / 2;
            
            // Count inversions in the left half
            inversionCount += mergeSortAndCount(arr, left, mid);
            
            // Count inversions in the right half
            inversionCount += mergeSortAndCount(arr, mid + 1, right);
            
            // Count inversions during the merge step
            inversionCount += mergeAndCount(arr, left, mid, right);
        }
        
        return inversionCount;
    }

    // Merge two sorted halves and count inversions
    private static int mergeAndCount(int[] arr, int left, int mid, int right) {
        int inversionCount = 0;
        
        // Sizes of two subarrays
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        // Temporary arrays to store the two subarrays
        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];
        
        // Copy data to temporary arrays
        System.arraycopy(arr, left, leftArray, 0, n1);
        System.arraycopy(arr, mid + 1, rightArray, 0, n2);
        
        // Merge the temporary arrays
        int i = 0, j = 0, k = left;
        
        while (i < n1 && j < n2) {
            // If the element in the left array is smaller, no inversion
            if (leftArray[i] <= rightArray[j]) {
                arr[k] = leftArray[i];
                i++;
            } else {
                // If the element in the right array is smaller, count inversions
                arr[k] = rightArray[j];
                inversionCount += (n1 - i); // All remaining elements in leftArray are greater
                j++;
            }
            k++;
        }
        
        // Copy the remaining elements of leftArray
        while (i < n1) {
            arr[k] = leftArray[i];
            i++;
            k++;
        }
        
        // Copy the remaining elements of rightArray
        while (j < n2) {
            arr[k] = rightArray[j];
            j++;
            k++;
        }
        
        return inversionCount;
    }

    // Wrapper function to count inversions in the entire array
    public static int countInversions(int[] arr) {
        return mergeSortAndCount(arr, 0, arr.length - 1);
    }

    public static void main(String[] args) {
        int[] arr = {5, 3, 2, 6, 1, 4};
        
        // Call the countInversions function and print the result
        int inversionCount = countInversions(arr);
        
        System.out.println("Number of inversions: " + inversionCount);
    }
}
