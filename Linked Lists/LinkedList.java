
public class LinkedList { 
    class Node {
        int data;
        Node next;

        public Node (int data){
            this.data = data;
            this.next = null;
        } 
    } 

    public static Node head;
    public static Node tail;
    public static int size; // Find size of a linkedList


    public void addFist(int data){
        // Step 1 = To Create a  new Node
        Node newNode = new Node(data);
        size++;
        if(head == null){ 
            head = tail = newNode;
            return ;
        }
        // Step 2 = newNode next point head
        newNode.next = head;

        // Step 3 = (head = newNode)
        head = newNode;
    } 



    public void addLast(int data) {
        Node newNode = new Node(data); // Step 1
        if(head == null){
            head = tail = newNode;
            return;
        }
        size++;
        tail.next = newNode; // Step 2
        tail = newNode; // Step 3
    } 



    public void print() {  // TC => O(n)
        // if(head == null){
        //     System.out.println("LinkedList is empty");
        //     return;
        // }
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data+ "->");
            temp = temp.next;
        }
        System.out.println("null");
    } 



    public void addmid(int idx, int data) { 
        if(idx == 0){
            addFist(data);
            return;
        }
        size++;
        Node newNode = new Node(data);
        Node temp = head;
        int i=0;
        while(i < idx-1){
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next =newNode;
    } 



    public int removeFirst(){ 
        if(size == 0){
            System.out.println("'The LinkedList is a Empty LinkedList'");
            return Integer.MIN_VALUE;
        } else if(size == 1){ 
            size = 0;
            int val = head.data;
            head = tail = null;
            return val;
        } 
        size--;
        int value = head.data;
        head = head.next;
        return value;
    }



    public int removeLast() {
        if(size == 0) {
            System.out.println("The LL is empty");
            return Integer.MIN_VALUE;
        } else if(size == 1) {
            size = 0;
            int value = head.data;
            head = tail = null;
            return value;
        }
        // Previous Node : i = size-2
        Node prev = head;
        for(int i=0; i<size-2; i++){
            prev = prev.next;
        }
        prev.next = null;
        int val = tail.data; // data of Tail( tail.data)
        tail = prev;
        size--;
        return val;
    } 



    public int IterativeSearch(int key) {  // Time Complexity => O(n)
        Node temp = head;
        int i=0;
        while(temp != null){
            if(temp.data == key){ // Key Is Found
                return i;
            }
            temp = temp.next; // Update temp to the nest node
            i++; // update the index to the next index
        }
        return -1; // Key is not found
    } 



    public int helper(Node head,int key){ // Helper Function For recursive search function 
        if(head == null){ // base case
            return -1;
        }
        if(head.data == key){ // check key is found or not
            return 0;
        }
        int index = helper(head.next, key);// TC => O(n), SP =>O(n) // call the helper function for next  node
        if(index == -1){ // not found in the next node 
            return -1;
        }
        return index+1;
    }

    public int recursiveSearch(int key){ // Recursive function for search 
        return helper(head, key); // Calling hre helpre function
    } 



    public void reverse(){
        // For remmber Create 3 variables and preform 4 steps
        Node prev = null; // var 1
        Node curr = tail = head; // var 2
        Node next; // var 3
        while(curr != null){
            next = curr.next; // step 1
            curr.next = prev; //step 2
            prev = curr; // step 3
            curr = next; // step 4
        }
        head = prev; // prev is arrived at the possition of the head of the linkedList
    }



    public void removeNthformEnd(int n){
        int size = 0;
        Node temp = head;
        while(temp != null){ // Calculating size od the Linkedlist
            temp = temp.next;
            size++;
        }
        if( n == size ){
            head = head.next; // if a single element the remove First element 
            return ;
        }
        // Now going to prev its present at idx = size - n form end
        int i = 1;
        Node prev = head;
        while(i < size - n){
            prev = prev.next; //prev = prev.next that's mean we are going to the next index
            i++;
        }
        prev.next = prev.next.next; // removing prev.next node and point to the next node
        return ;
    }  



    public boolean checkPalindrome(){
        // Base case or corner case 
        if(head == null || head.next == null){
            return true;
        }
        // step 1: Find the midNode of the LinkedList

        Node midlNode = findMidNode(head);  // Calling Helper Function for find the midNode

        // step 2: Reverse the 2nd half(Right half) of the LinkedList

        Node prev = null;
        Node curr = midlNode;
        Node next;

        while (curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // Check The left half and ight half is equal or not 

        Node right = prev; //Right is The head of the 2nd half of the linkedlist
        Node left = head; // Left is the head of the 1 st half of the llinkedList

        while(right != null){
            if(left.data != right.data){
                return false;
            }
            right = right.next;  // Update for check the next Node of right half
            left = left.next;  // Update for check The next Node of the 1st half
        }
        return true;
    }

    public Node findMidNode(Node head) {  // This function is helpre function of checkPalindrome function
        // Using Slow-Fast Apporatch
        Node slow = head; // Initialize the slow with head of the node 
        Node fast = head; // Initialized the Fast with Head of the Node
        while(fast != null && fast.next != null){
            slow = slow.next; // slow in moving 1 Node at a time 
            fast = fast.next.next; // Fast is moving 2 Node at a time 
        }
        return slow; // This is our midNode and now we Returnig The midNode
    }

    
    public static boolean DetectCycle(Node head){  // Using Floyd's Cycle Detection Algorithm
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){  // Leniar LinkedList Traverse
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast ){  // Cycle is Detected or exist
                return true;
            }
        }
        return false; //Cycle dose not exist
    } 

    public static void removeCycle(){ // Function for remove the cycle if the cycle is present in ant LinkedList
        // 1 step = Detect the cycle
        Node slow = head;
        Node fast = head;
        boolean Cycle = false;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                Cycle = true;
                break; // This is the point where meeating 1st time 
            }

        }
        if(Cycle == false){
            return ; // Cycle dose not exist
        }

        // 2 step = Find the second meeting point 
        slow = head;
        Node prev = null;
        while(slow != fast){
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }
        // After the loop we get the 2nd meeting point and we get the prev as a last node of the cycle
        // 3 step = Last node point to the null
        prev.next = null;
    } 


    private Node getMidNode(Node head) {  // helpre function for merge sort 
        Node slow = head;
        Node fast = head.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow; // Mid node as slow 

    } 

     
    private Node merge(Node Lp,Node Rp) {  // helper Function for mergeSort
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;

        while(Lp != null && Rp != null){
            if(Lp.data <= Rp.data){

                temp.next = Lp;
                Lp = Lp.next;
                
            } else{

                temp.next = Rp;
                Rp = Rp.next;
            }
            temp = temp.next;
        } 

        while(Lp != null){
            temp.next = Lp;
            Lp = Lp.next;
            temp = temp.next;
        }
        while(Rp != null){
            temp.next = Rp;
            Rp = Rp.next;
            temp = temp.next;
        }
        
        // while(Lp != null){
        //     temp.next = Lp;
        //     Lp = Lp.next;
        //     temp = temp.next;
        // }
        // while(Rp != null){
        //     temp.next = Rp;
        //     Rp = Rp.next;
        //     temp = temp.next;
        // } 
      
        return mergedLL.next;
    }
    public Node mergeSorte(Node head){ 
        
        // base case 
        if(head == null || head.next == null){
            return head;
        }
        // 1st step = Find The midNode od the linkedList
        Node midNode = getMidNode(head);

        // 2 step = Divide the Linkedlist in to two part(leftHalf and rightHalf)and call for lefthalf and righthalf
        Node rightHead = midNode.next;
        midNode.next = null;
        Node Lp = mergeSorte(head);
        Node Rp = mergeSorte(rightHead);

        // 3 step = Merge the LeftHalf and RightHalf of the linkedList
        Node finalHead = merge(Lp,Rp);
        return finalHead;
    } 


    public static void zigZagLL() {
        // 1 step : Find the MidNode of the Linkedlist
        Node slow = head;
        Node fast = head.next;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        Node Mid = slow;
        Node rightHalfHead = Mid.next; // Head of the 2nd half of the linkedList
        Mid.next = null; // Dividing the LinkedList in to two part(left and right)


        // 2 step : reverse the 2nd half of the LinkedList
        Node curr = rightHalfHead;
        Node prev = null;
        Node next;
        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        Node left = head;
        Node right = prev;
        Node nextL,nextR;

        // 3 step : Alternate merging of the 1st half and 2nd half of the LinkedList
        while(left != null && right != null){
            // 4 step fo contert the LinkedList in to the zigzag fashion
            nextL = left.next;
            left.next = right;

            nextR = right.next;
            right.next = nextL;

            //2 step For Update left and right
            left = nextL;
            right = nextR;
        }
    }
    public static void main(String args[]){
        LinkedList ll = new LinkedList();
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);
        ll.print();
        // ll.head = ll.mergeSorte(ll.head);
        ll.zigZagLL();
        ll.print();
        
    }
}