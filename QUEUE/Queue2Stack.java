
import java.util.*;

public class Queue2Stack {

    static class Queue {

        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();

        public static boolean isEmpty() {
            return s1.isEmpty();
        }

        // Add 
        public static void add(int data) {

            while (!s1.isEmpty()) { // s1 Jab tak khali na ho jaye tab tak s1.data ko transfer s2 main 
                s2.push(s1.pop());
            }
            // After the while loopthe s1 is null then push the new data
            s1.push(data);

            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }
        }

        // Remove
        public static int remove() {
            if (isEmpty()) {
                System.out.println("The queue is empty");
                return -1;
            }

            return s1.pop();
        }

        // Peek
        public static int peek() {
            if (isEmpty()) {
                System.out.println("The queue is Empty");
                return -1;
            }

            return s1.peek();
        }
    }

    public static void main(String args[]) {
        Queue q = new Queue();
        q.add(5);
        q.add(4);
        q.add(3);

        while(!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}
