
import java.util.*;

public class interLeave2Queue {
    public static void interLeave(Queue<Integer> orgQ) {

        Queue<Integer> newQ = new LinkedList<>();

        int size = orgQ.size();

        for(int i=0; i<size/2; i++) {
            newQ.add(orgQ.remove());
        }

        while(!newQ.isEmpty()) {
            orgQ.add(newQ.remove());
            orgQ.add(orgQ.remove());
        }
        System.out.println();
    }

    public static void main(String args[]) {

        Queue<Integer> orgQ = new LinkedList<>();

        orgQ.add(1);
        orgQ.add(2);
        orgQ.add(3);
        orgQ.add(4);
        orgQ.add(5);
        orgQ.add(6);
        orgQ.add(7);
        orgQ.add(8);
        orgQ.add(9);
        orgQ.add(10);
        interLeave(orgQ);

        while(!orgQ.isEmpty()) {
            System.out.println(orgQ.remove());
        }
    }
}
