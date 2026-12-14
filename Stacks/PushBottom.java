import java.util.*;

public class PushBottom{ 
    public static void pushAtBottom(Stack<Integer> s, int data){
        if(s.isEmpty()){
            s.push(data); // when the stack is properly empty then push the data
            return ;
        }

        int top = s.pop(); // remove the top data for easy to push at bottom
        pushAtBottom(s, data); // call for next data 
        s.push(top); // After Push new data at bottom the push the remove,s data in the same manner 
        
    }
    public static void main(String args[]){
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);

        int data = 4;
        pushAtBottom(s, data);
        while(!s.isEmpty()){
            System.out.println(s.pop());
        }
    }
}