import java.util.*;

public class reverseString { 
    public static String reverseStr(String str){
        Stack<Character> s = new Stack<>();

        int idx = 0;
        while(idx < str.length()){ // Creat a New Stack And add Push element 
            s.push(str.charAt(idx));
            idx++;
        }
        StringBuilder result = new StringBuilder("");

        while(!s.isEmpty()){ // To pop element From the stack 
            char curr = s.pop(); // Pop,th element sotre the curr
            result.append(curr); // All Char is present in the curr those element add to the result 
        }
        return result.toString(); // Return StringBuilder value to string that,s why using toString() function
    }
    public static void main(String args[]){ 
       String str = "abs";
       String result = reverseStr(str);
       System.out.println(result);
    }
}