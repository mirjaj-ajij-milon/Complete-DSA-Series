import java.util.ArrayList;

public class StackA { // Stack Using ArrayList

    static class Stack {

        static ArrayList<Integer> list = new ArrayList<>();

        public static boolean isEmpty() { // TC => O(1)
            return list.size() == 0;
        }

        // 1: push function
        public static void push(int data) { // TC => O(1)
            list.add(data);
        }

        // 2: pop
        public static int pop() { // TC => O(1)
            if (isEmpty()) {
                return -1; // Indicate that the stack is empty
            }
            int top = list.get(list.size() - 1); // size -1 => Last element of the arrayList
            // remove the top element
            list.remove(list.size() - 1);
            return top;
        }

        // 3: peek operation
        public static int peek() { // TC => O(1)
            if (isEmpty()) {
                return -1; // Indicate that the stack is empty
            }
            return list.get(list.size() - 1);
        }

        // 4: size operation
        public static int size() { // TC => O(1)
            return list.size();
        }
    }

    public static void main(String args[]) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);

        while (s.size() != 0) {
            System.out.println(s.peek());
            s.pop();
        }
    }
}