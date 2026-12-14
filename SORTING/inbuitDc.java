import java.util.*;

public class inbuitDc {

    public static void printarray(Integer arr[]) { // Updated to Integer[]
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]) {
        Integer arr[] = {5, 4, 1, 3, 2};

        // Sort the array in reverse order
        Arrays.sort(arr, Collections.reverseOrder());

        // Print the sorted array
        printarray(arr);
    }
}