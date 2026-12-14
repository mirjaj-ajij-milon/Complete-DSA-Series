
import java.util.*;

public class ChocolaProblem {

    public static void main(String args[]) {
        Integer verCost[] = {2, 1, 3, 1, 4};
        Integer horCost[] = {4, 1, 2};
        Arrays.sort(verCost);
        Arrays.sort(horCost);

        int h = 0, v = 0;
        int hp = 1, vp = 1;

        int minCost = 0;

        while (h < horCost.length && v < verCost.length) {

            if (verCost[v] <= horCost[h]) { // do hoiriazontal cut
                minCost += (horCost[h] * vp);
                hp++;
                h++;
            } else {
                minCost += (verCost[v] * hp);
                vp++;
                v++;
            }
        }

        while (h < horCost.length) {
            minCost += (horCost[h] * vp);
            hp++;
            h++;
        }

        while (v < verCost.length) {
            minCost += (verCost[v] * hp);
            vp++;
            v++;
        }

        System.out.println("The min cost to cut : " + minCost);
    }
}
