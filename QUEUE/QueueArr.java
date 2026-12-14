

public class QueueArr{ 
    static class Queue{
        static int arr[];
        static int rear;
        static int size;
        Queue(int n){ 
            arr = new int[n];
            size = n;
            rear = -1;
        }

        // Check If its Empty or not 
        public static boolean isEmpty() {
            return rear == -1;
        }

        // Add Oparation
        public static void add(int data){
            if(isEmpty()){
                System.out.println("The Queue Is empty");
                return;
            }
            rear = rear + 1;
            arr[rear] = data;
        }

        // Remove Oparatuion
        public static int remove(){
            if(isEmpty()){
                System.out.println("The Queue is empty");
                return -1;
            }

            int front = arr[0];
            for(int i=0; i<rear; i++){
                arr[i] = arr[i+1];
            }
           rear = rear - 1;
            return front;
        }

        // Peek Oparation 
        public static int peek() {
            if(isEmpty()){
                System.out.println("the Queue is empty");
                return -1;
            }
            return arr[0];
        }
    }
    public static void main(String args[]){
        Queue q = new Queue(5);
        q.add(8);
        q.add(9);
        q.add(4);

        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}