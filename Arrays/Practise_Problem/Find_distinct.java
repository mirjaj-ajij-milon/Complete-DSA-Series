
import java.util.HashMap;

public class Find_distinct {

    // O(n^2)
    public static boolean isDuplicate(int arr[]) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean find_Duplicate(int arr[]) {
        int n = arr.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            if (map.containsKey(arr[i])) {
                return true;
            }

            map.put(arr[i], i);
        }

        return false;
    }

    public static void main(String args[]) {

        int arr[] = { 1, 2, 3, 1 };
        System.out.println(isDuplicate(arr));
        System.out.println(find_Duplicate(arr));
    }
}
