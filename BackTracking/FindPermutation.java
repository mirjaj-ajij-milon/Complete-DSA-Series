public class FindPermutation{ 
   
    public static void printPermutation(String str, String ans){ 
        if(str.length() == 0){
            System.out.println(ans); 
            return;
        }

        // Recursion
        for(int i=0; i<str.length(); i++){
            char curr = str.charAt(i);
            // Remove iTh Char ex. "abcde", ab + de => "abde" , c id removed
            String Newstr = str.substring(0,i) + str.substring(i+1);
            printPermutation(Newstr, ans + curr);
        }
    }
    public static void main (String args[]){ 
        String str = "abc"; // n = 3 The Permutation id n! = 3! = 6
        printPermutation(str, "");
    }
}