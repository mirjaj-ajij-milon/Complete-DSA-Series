
import java.util.*;

public class firstNonRepeating {

    public static void firstNonRepeating(String str) {
        int freq[] = new int[26];
        Queue<Character> q = new LinkedList<>();
        for(int i=0; i<str.length(); i++) {
            char ch = str.charAt(i);
            q.add(ch);
            freq[ch- 'a']++;

            while (!q.isEmpty() && freq[q.peek() -'a'] > 1){ // After The while Loop We have to Case 
                q.remove();
            }

            //1 case -  q is empty
            if(q.isEmpty()) {
                System.out.print(-1+" ");
            } // Non reapeting available at front of q 
            else {
                System.out.print(q.peek()+" ");
            }

            System.out.println();

        }
    }

    public static void main(String args[]) {
        String str = "aabb";
        firstNonRepeating(str);
    }
}
