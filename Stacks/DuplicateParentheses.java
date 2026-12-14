import java.util.*;

public class DuplicateParentheses{ 
    public static boolean isDuplicate(String str){
        Stack<Character> s = new Stack<>();

        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            // Closing parentheses case 
            if(ch == ')'){ 
                int count = 0;
                while(s.peek() != '('){ // jab tak koi pair nahi mil jata tab tar run hoga 
                    s.pop();
                    count ++; // item count like how many item present is stack (a,b,-,+)
                }
                if(count < 1){
                    return true; // duplicate exisst
                } else{
                    s.pop(); // Pop Opening pair which is matching like () this and remove this 
                }

            }else{ // Opening Parentheses case 
                s.push(ch); // add Opening parentheses present in tjhe given string 

            }
        }
        return false;
        
    }
    public static void main(String args[]){
        String str = "((a+b))";
        System.out.println(isDuplicate(str));
    }
}