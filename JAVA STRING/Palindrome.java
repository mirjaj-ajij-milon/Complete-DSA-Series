import java.util.*;
public class Palindrome{
    public static boolean isPalindrome(String str){
        int n = str.length();
        for(int i = 0; i<str.length()/2;i++){
            if(str.charAt(i) != str.charAt(n-i-1)){
               return false;
            }
        }
        return true;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        String name ;
        System.out.println("Please Enter a String Do you Check : ");
        name = sc.nextLine();

        if(isPalindrome(name) == true){
            System.out.println(" The number is a palindrome number ");
        }
        else{
            System.out.println("Not a palindrome number ");
        }
        
    }
}