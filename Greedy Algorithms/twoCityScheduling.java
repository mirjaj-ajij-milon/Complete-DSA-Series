// find the min cost to schedle to meeting in two city

import java.util.*;

public class twoCityScheduling {

    public static int minCost(int costs[][]) {


        Arrays.sort(costs, (a, b) -> {
            int costSaveA = a[1] - a[0];
            int costSaveB = b[1] - b[0];

            if (costSaveA > costSaveB) {  // no need to swap
                return -1;
            } else if (costSaveA < costSaveB) { // need to swap
                return +1;
            } else {
                return 0; // both are equals 
            }
        });

        int n = costs.length;
        int minReqCost = 0;

        for(int i=0; i<n/2; i++){  // first most costsaving half
            minReqCost += costs[i][0];
        }

        for(int i=n/2; i<n; i++){ // remains half to n  of 2nd col means second city cost
            minReqCost += costs[i][1];
        }

        return minReqCost;
    }

    public static void main(String args[]) {
        int costs[][] = {{10, 20}, {30, 200}, {400, 50}, {30, 20}};
        System.out.println(minCost(costs));
    }
}
