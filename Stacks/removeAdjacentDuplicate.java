
import java.util.*;

class Pair {

    char chr;
    int freq;

    public Pair(char c, int f) {
        this.chr = c;
        this.freq = f;
    }
}

public class removeAdjacentDuplicate {

    public static String removeDuplicate(String s) {  // Part 1
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (st.isEmpty() == false && st.peek() == ch) {
                st.pop();
            } else {
                st.push(ch);
            }
        }

        StringBuilder ans = new StringBuilder();

        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        ans.reverse();
        return ans.toString();
    }

    public static String removeKAdjacent(String s, int k) { // Part 2
        Stack<Pair> st = new Stack<>();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);

            if(st.isEmpty() == false && st.peek().chr == ch){
                st.peek().freq++;

                if(st.peek().freq == k){
                    st.pop();
                }
            }else{
                Pair p = new Pair(ch, 1); // first character entry with freq 1
                st.push(p);

            }
        }

        // After remove the k the adjacent from stack remains char will be ans
        StringBuilder ans = new StringBuilder();

        while(!st.isEmpty()){
            char ch = st.peek().chr;
            int freq = st.peek().freq;
            st.pop();

            for(int i=1; i<= freq; i++){ // ex-> freq(a) = 2, pop 'aa'
                ans.append(ch);
            }
        }

        ans.reverse();
        return ans.toString();
    }

    public static void main(String args[]) {
        String str = "abbabaskdaassccdscds";
        String str2 = "caaadbaseeed";
        System.out.println(removeDuplicate(str));  // Part 1
        System.out.println(removeKAdjacent(str2, 3));
    }
}
