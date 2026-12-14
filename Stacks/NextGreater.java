import java.util.*;

public class NextGreater{
    public static void main(String args[]){
        Stack<Integer> s = new Stack<>();
        int arr[] = {6,8,0,1,3};
        int n = arr.length;
        int nextgrtr[] = new int[n];

        for(int i=n-1; i>=0; i--){
            // 1 while loop 
            while(!s.isEmpty() && arr[s.peek()] <= arr[i]){ // check karna hai jab tak stack khali na ho jaye and  
                s.pop();                                    // jab tak i se 6ota element hai tab tak u pop karna hai 
            }

            // 2 check if else
            if(s.isEmpty()){
                nextgrtr[i] = -1; // stack is empty then no gerater element exist
            }
            else{
                nextgrtr[i] = arr[s.peek()]; // other wise stack ki top element is the greater element 
            }

            // 3 push element 
            s.push(i); // push the idx of i on stack 
        }

        for(int i=0; i<nextgrtr.length; i++){
            System.out.print(nextgrtr[i]+" ");
        }
    }
    /* This Q Having 4 Form : 
     * 1: NextGreater Right side => done
     * 2: NextGreater Left side => for(i=0 to arr.length; i++)
     * 3: NextSmaller Right side => only while ki 2nd condition change arr[s.peek()] >= arr[i]
     * 4: NextSmaller Left side =>  for(i=0 to arr.length; i++) and arr[s.peek()] >= arr[i]
     */
}