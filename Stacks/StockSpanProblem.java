import java.util.*;

public class StockSpanProblem{ 
    public static void stockSpan(int stock[], int span[]){
        Stack<Integer> s = new Stack<>();
        span[0] = 1;  // First day's span is always 1

        s.push(0);  // Push the index of the first element
        for(int i=1; i<stock.length; i++){  // The loop for every days 
           
            int currPrise = stock[i];

             // Pop from stack until we find a greater price in the past
            while(!s.isEmpty() && currPrise > stock[s.peek()]){  // s.peek()  se idx nikala jo stack pe store tha and stock[] lake unka value ko access kiya
                s.pop();
            }
            if(s.isEmpty()){
                span[i] = i+1; // for last day th element whwn the stack is null
            }else{
                int prevHight = s.peek();
                span[i] = i-prevHight;
            }
            s.push(i);
        }
    }
       
    
    public static void main(String args[]){
        int stock[] = {80,20,50,80,10};
        int span[] = new int[stock.length];
        stockSpan(stock, span);

        for(int i=0; i<span.length; i++){
            System.out.println(span[i] +" ");
        }
    }
}