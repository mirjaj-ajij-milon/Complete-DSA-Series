
import java.util.PriorityQueue;

public class SlidingWindow {

    public static class Pair implements Comparable<Pair> {

        int val;
        int idx;

        public Pair(int v, int i) {
            this.val = v;
            this.idx = i;
        }

        @Override
        public int compareTo(Pair p2) {
            // ascending order 
            // return this.val - p2.val
            //decsending order
            return p2.val - this.val;
        }
    }

    public static int[] slidingWindowMax(int arr[], int k) {
        int n = arr.length;
        int res[] = new int[n - k + 1];

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        for (int i = 0; i < k; i++) {
            pq.add(new Pair(arr[i], i));
        }

        res[0] = pq.peek().val;

        for (int i = k; i < n; i++) {
            while (pq.size() > 0 && pq.peek().idx <= (i - k)) {
                pq.remove();
            }
            pq.add(new Pair(arr[i], i));

            res[i - k + 1] = pq.peek().val;
        }
        return res;
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]) {
        int arr[] = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        printArr(slidingWindowMax(arr, k));
    }
}
