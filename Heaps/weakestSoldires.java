
import java.util.*;

public class weakestSoldires {

    static class Row implements Comparable<Row> {

        int soldier;
        int idx;

        public Row(int s, int i) {
            this.soldier = s;
            this.idx = i;
        }

        @Override
        public int compareTo(Row r2) {
            if (this.soldier == r2.soldier) {
                return (this.idx - r2.idx);
            } else {
                return (this.soldier - r2.soldier);
            }
        }
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]) {
        PriorityQueue<Row> pq = new PriorityQueue<>();
        int arr[][] = {{1, 0, 0, 0}, {1, 1, 1, 1}, {1, 0, 0, 0}, {1, 0, 0, 0}};
        int k = 2;
        for (int i = 0; i < arr.length; i++) {
            int totalSoldire = 0;
            for (int j = 0; j < arr[0].length; j++) {
                totalSoldire += arr[i][j] == 1 ? 1 : 0;
            }
            pq.add(new Row(totalSoldire, i));
        }

        int ans[] = new int[k];
        for (int i = 0; i < k; i++) {
            Row r = pq.poll();
            ans[i] = r.idx;
        }

        printArr(ans);
    }
}
