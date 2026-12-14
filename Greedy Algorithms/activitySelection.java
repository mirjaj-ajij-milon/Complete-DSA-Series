
import java.util.*;

public class activitySelection {

    public static void activitySelection(int st[], int end[]) {
        ArrayList<Integer> ans = new ArrayList<>();
        int maxAct = 0;

        maxAct = 1;
        ans.add(0);
        int lastChosenAct = end[0];

        for (int i = 1; i < end.length; i++) {
            if (st[i] >= lastChosenAct) {
                maxAct++;
                ans.add(i);
                lastChosenAct = end[i];
            }
        }

        System.out.println("Max Act is : " + maxAct);
        for (int i = 0; i < ans.size(); i++) {
            System.out.print("A" + ans.get(i) + " ");
        }

    }

    public static void actSel(int arr[][]) {
        ArrayList<Integer> ans = new ArrayList<>();
        int maxAct;

        maxAct = 1;
        ans.add(arr[0][0]);
        int last = arr[0][2];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i][1] >= last) {
                maxAct++;
                ans.add(arr[i][0]);
                last = arr[i][2];
            }
        }

        System.out.println("maxAct : " + maxAct);
        for (int i = 0; i < ans.size(); i++) {
            System.out.print("A" + ans.get(i) + " ");
        }
    }

    public static void main(String args[]) {
        int start[] = {1, 3, 0, 5, 8, 5};
        int end[] = {2, 4, 6, 7, 9, 9};

        int twoDarry[][] = new int[start.length][3];  // id the end time is not given sort already
        for (int i = 0; i < start.length; i++) {
            twoDarry[i][0] = i; //store index 0th col
            twoDarry[i][1] = start[i]; //store start value 1st col
            twoDarry[i][2] = end[i]; //store end value 2nd col
        }

        Arrays.sort(twoDarry, Comparator.comparingDouble(o -> o[2])); // sort on based 2nd colom of arr that is end time
        // activitySelection(start, end);
        actSel(twoDarry);
    }
}
