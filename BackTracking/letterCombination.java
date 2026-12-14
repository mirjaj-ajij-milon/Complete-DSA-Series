import java.util.ArrayList;

public class letterCombination {

    public static void recursion(int i, String digits, String map[], String result, ArrayList<String> ans) {
        if (i == digits.length()) {  // if i == digits.length() its mean all the digits are traversed
            ans.add(result); // Add the result to the ArrayList ans and return the result value to the main function 
            return;
        }
        char ch = digits.charAt(i); // get the char which is present in the index of i
        int num = ch - '0'; // Convert char to int (ex- '2' - 0 => int 2) this 2 is track the index of map Array
        String str = map[num];  // map[2] = "abc"

        for (int j = 0; j < str.length(); j++) {
            recursion(i + 1, digits, map, result + str.charAt(j), ans); //Recursive call
        }
        return;
    }

    public static ArrayList<String> letterCom(String digits) {
        ArrayList<String> ans = new ArrayList<>(); // Create arrayList to store the result value
        String map[] = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        String current = "";
        recursion(0, digits, map, current, ans);
        return ans;
    }

    public static void main(String args[]) {
        String digits = "89";
        ArrayList<String> combinations = letterCom(digits); //call the function and store the result in the combinations
        System.out.println(combinations);
    }
}
