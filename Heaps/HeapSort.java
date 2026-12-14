
public class HeapSort {

    public static void heapify(int arr[], int idx, int size) {
        int left = 2 * idx + 1;
        int right = 2 * idx + 2;
        int maxIdx = idx;

        if (left < size && arr[left] > arr[maxIdx]) {
            maxIdx = left;
        }

        if (right < size && arr[right] > arr[maxIdx]) {
            maxIdx = right;
        }

        if (maxIdx != idx) {
            int temp = arr[idx];
            arr[idx] = arr[maxIdx];
            arr[maxIdx] = temp;
            heapify(arr, maxIdx, size);
        }
    }

    public static void HeapSort(int arr[]) {
        int size = arr.length;

        // step build the max heap
        for (int idx = size / 2; idx >= 0; idx--) {
            heapify(arr, idx, size);
        }

        // step 2 push largest to end
        // loop is st n-1 to 1
        for (int i = size - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            int remainSize = i;

            heapify(arr, 0, remainSize);
        }

    }

    public static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = { 1,2,4,5,3 };
        HeapSort(arr);
        System.out.println("Sorted array is");
        printArray(arr);
    }
}
