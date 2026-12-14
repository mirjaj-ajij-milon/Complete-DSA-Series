import java.util.LinkedList;

public class mergeSortLinkedList{ 
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    // Function for Merge Sort
    private Node mergeSort(Node list){ 
        // 1 step: To find the mid of the linkedList

        Node mid = getMid(list); 
        Node RH = mid.next;
        mid.next = null;

        // 2 step: call merge sort recursivly for Lp and Rp
        Node left = mergeSort(head);
        Node right = mergeSort(RH);

        return merge(left, right);

    }  

    private Node merge(Node left, Node right){
        Node dummy = new Node(-1);
        Node temp = dummy;

        while(left != null && right != null){
            if(left.data <= right.data){
                temp.next = left;
                left = left.next;
            } else{
                temp.next = right;
                right = right.next;
            }
            temp = temp.next;
        }
        return dummy.next;
    }

    private Node getMid(Node list){
        Node slow = head;
        Node fast = head.next;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public static void main(String args[]){ 
        LinkedList<Integer> list = new LinkedList<>();
        list.add(5);
        list.add(8);
        list.add(3);
        list.add(2);
        list.add(6);
        list.add(9);
        list.add(10);
        System.out.println(list);
       
    }
}