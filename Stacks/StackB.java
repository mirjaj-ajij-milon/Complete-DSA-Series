
public class StackB {  // Srtack using LinkedList 

    static class Node {

        int data;
        Node next;

        Node(int data) { // Constructor Node 
            this.data = data;
            this.next = null;
        }
    }

    static class stack {

        static Node head = null;

        public static boolean isEmpty() { // is the LinkedList is empty
            return head == null;
        }

        // 1: Push Operation 
        public static void push(int data) {
            Node nwNode = new Node(data);
            if (isEmpty()) {
                head = nwNode;
                return;
            }
            nwNode.next = head;
            head = nwNode;
        }

        // pop Operation
        public static int pop() {
            if (isEmpty()) {
                return -1;
            }
            int top = head.data;
            head = head.next;
            return top;
        }

        // Peek Operation 
        public static int peek() {
            if (isEmpty()) {
                return -1;
            }
            return head.data;
        }

    }

    public static void main(String args[]) {
        stack s = new stack();
        s.push(1);
        s.push(2);
        s.push(3);

        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
    }
}
