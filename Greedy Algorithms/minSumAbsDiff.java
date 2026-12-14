
import java.util.*;

public class minSumAbsDiff {

    public static int minSumAbsDiff(int A[], int B[]) {
        Arrays.sort(A);
        Arrays.sort(B);

        int mindiff = 0;
        for (int i = 0; i < A.length; i++) {
            mindiff += Math.abs(A[i] - B[i]);
        }
        return mindiff;
    }

    public static void main(String args[]) {
        int arr1[] = {4, 1, 8, 7};
        int arr2[] = {2, 3, 6, 5};

        System.out.println("Min sim abs diff : " + minSumAbsDiff(arr1, arr2));
    }
}
