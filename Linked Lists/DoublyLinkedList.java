





public class DoublyLinkedList{ 
    public static class Node{
        int data;
        Node next;
        Node prev;
        public Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    } 
    public static Node head;
    public static Node tail;
    public static int size;


    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
        

    } 

    public void addLast(int data) {
        Node newNode = new Node(data);
        size ++;
        if(head == null){
            head = tail = newNode;
            return;
        } 
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;

    } 

    public int removeFirst() {
        if(head == null){
            System.out.println("Doubly LinkedList is empty");
            return Integer.MIN_VALUE;
        }

        if(size == 1){ 
            int value = head.data;
            head = tail = null;
            size--;
            return value;
        }
        int value = head.data;
        head = head.next;
        head.prev = null;
        size--;
        return value;

    } 

    public void reverse() {
        Node curr = head;
        Node prev = null;
        Node next;

        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            curr.prev = next; // point prev of that Node when its reverse prev beComes Next

            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public void print() {
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + "<->");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public static void main(String args[]){
        DoublyLinkedList Dll = new DoublyLinkedList();
        Dll.addFirst(3);
        Dll.addFirst(2);
        Dll.addFirst(1);
        Dll.addLast(4);
        Dll.addLast(5);
        Dll.print();
        Dll.reverse();
        Dll.print();
        System.err.println(size+"");
    }
}