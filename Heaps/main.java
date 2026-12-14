
import java.util.*;

public class main {

    public static class Students implements Comparable<Students> {  // we use here Method ovverride

        String name;
        int rank;

        public Students(String n, int r) {
            this.name = n;
            this.rank = r;
        }

        @Override
        public int compareTo(Students s2) {
            return this.rank - s2.rank;
        }
    }

    public static void main(String args[]) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(); // Give accending order priority
        PriorityQueue<Integer> pq2 = new PriorityQueue<>(Comparator.reverseOrder()); // Give decending order priority 
        PriorityQueue<Students> s = new PriorityQueue<>();
        pq.add(3); // add O(logn)
        pq.add(5);
        pq.add(2);

        s.add(new Students("Mirjaj", 4));
        s.add(new Students("Ajij", 8));
        s.add(new Students("Milon", 24));
        s.add(new Students("Dilu", 14));
        while(!s.isEmpty()){
            System.out.println(s.peek().name + " " + " -> " + s.peek().rank);
            s.remove();
        }

        // while (!pq.isEmpty()) {
        //     System.out.print(pq.peek() + " "); // peek O(1)
        //     pq.remove(); // O(logn)
        // }
        // System.out.println();
        System.out.println( 6 ^ 2);

    }
}
