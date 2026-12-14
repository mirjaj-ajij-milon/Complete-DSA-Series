public class queueLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null; //  Corrected
        }
    }

    static class Queue {
        static Node head = null;
        static Node tail = null;

        public static boolean isEmpty() {
            return head == null && tail == null;
        }

        public static void add(int data) { // Enqueue
            Node newNode = new Node(data);
            if (head == null) {
                head = tail = newNode;
                return;
            }
            tail.next = newNode; // Append new node after tail
            tail = newNode; //  Move tail to the new node
        }

        public static int remove() { // Dequeue
            if (isEmpty()) {
                System.out.println("The Queue is empty");
                return -1;
            }

            int front = head.data;
            if (head == tail) { // Single element case
                head = tail = null;
            } else {
                head = head.next;
            }
            return front;
        }

        public static int peek() {
            if (isEmpty()) {
                System.out.println("The Queue is empty");
                return -1;
            }
            return head.data;
        }
    }

    public static void main(String args[]) {
        Queue q = new Queue();
        q.add(5);
        q.add(4);
        q.add(3);
        q.add(2);
        q.add(1);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}