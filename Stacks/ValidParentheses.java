
import java.util.*;

public class ValidParentheses {

    public static boolean isValidParentheses(String str) {
        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {  // OpenIng Case 
                s.push(ch);
            } else { // Closing Casse
                if (s.isEmpty()) { // If stack is null Thats means no opening parentheses "))))))}}]" like this 
                    return false;
                }
                if ((s.peek() == '(' && ch == ')') // Pair Forming of not 
                        || (s.peek() == '{' && ch == '}')
                        || (s.peek() == '[') && ch == ']') {
                    s.pop();
                }

            }
        }
        // if (s.isEmpty()) { // Is Totaly Stack is null So True
        //     return true;
        // } else {
        //     return false; // Not null thats mean invalid parentheses is present in the stack
        // }
        return s.isEmpty();

    }

    public static void main(String args[]) {
        String str = "{}{})()[()]]";
        System.out.println(isValidParentheses(str));
    }
}
