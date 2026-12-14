
import java.util.*;

public class NearestCar {

    public static class Point implements Comparable<Point> {

        int x;
        int y;
        int idx;
        int distSq;

        public Point(int x, int y, int idx, int distSq) {
            this.x = x;
            this.y = y;
            this.idx = idx;
            this.distSq = distSq;
        }

        @Override
        public int compareTo(Point p2) {
            return this.distSq - p2.distSq;
        }
    }

    public static void main(String args[]) {
        int pts[][] = {{3, 3}, {5, -1}, {-2, 4}};
        int k = 2;
        PriorityQueue<Point> pq = new PriorityQueue<>();
        for (int i = 0; i < pts.length; i++) {
            int Xsq = pts[i][0] * pts[i][0];
            int Ysq = pts[i][1] * pts[i][1];
            int distSq = Xsq + Ysq;

            pq.add(new Point(pts[i][0], pts[i][1], i, distSq));
        }

        // int ans[][] = new int[k][2];

        for (int i = 0; i < k; i++) {
            System.out.print("Car" + pq.remove().idx + " ");
            // Point p = pq.poll();
            // ans[i][0] = p.x;
            // ans[i][1] = p.y;
        }

        // for (int i = 0; i < ans.length; i++) {
        //     System.out.print(ans[i][i] + " ");
        // }
        System.out.println();
    }
}
