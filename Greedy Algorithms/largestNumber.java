
import java.util.*;

public class largestNumber {

    public static String leargestNumber(int nums[]) {  // time O(nlogn)  space = O(n);
        String arr[] = new String[nums.length];

        for (int i = 0; i < nums.length; i++) {
            arr[i] = "" + nums[i]; //int element copy a new arr and make string 
        }

        Arrays.sort(arr, (a, b) -> {
            String x = a + b;  // a=68,b=52 a+b = 6852
            String y = b + a; // a=76, b=94 b+a=9476


            // Which is large number check is a+b or b+a?
            if (x.compareTo(y) < 0) { // the x is lees the y need to swap 
                return +1;
            } else if (x.compareTo(y) > 0) { // x is gretter then y , no need to swap
                return -1;
            } else {
                return 0; // if both are equals
            }
        });

        StringBuilder res = new StringBuilder();

        for (String element : arr) {  // pic every element from arr and append it res
            res.append(element);
        }

        if (res.length() == 0 || res.charAt(0) == '0') { // if res = "000" then return "0";
            return "0";
        }

        return res.toString();
    }

    public static void main(String args[]) {
        int nums[] = {5, 87, 9, 65, 8};
        System.out.println(leargestNumber(nums));
    }
}
