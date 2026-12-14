
public class SelectionSort {

    public static void selection_sort(int arr[]) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minPos = i; // let suppose minPos is curr pos
            for (int j = i + 1; j < n - 1; j++) {
                if (arr[minPos] > arr[j]) {
                    minPos = j;
                }
            }

            int temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i] = temp;
        }
    }

    // print array
    public static void printarr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");

        }
        System.out.println();
    }

    public static void main(String args[]) {
        int arr[] = { 2, 6, 4, 3, 1, 7, 5, 8 };
        System.out.print("Before Sorting : ");
        printarr(arr);
        selection_sort(arr);
        System.out.print("After Sorting : ");
        printarr(arr);
    }
}