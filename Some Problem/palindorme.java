import java.util.*;

public class palindorme{
    public static void main( String args[]){
      Scanner sc = new Scanner(System.in);
      System.out.println("Please enter the number : ");
      int palindrome = sc.nextInt();

    
      if(ispalindrome(palindrome)){
          System.out.println("The number is  = " + palindrome +  " : palindrome number");
          } else{
            System.out.println("The number is  = " + palindrome + " :  not a palindrome number");

          }

    }

    public static boolean ispalindrome(int number){
       
        int palindorme = number;
        int revrese = 0;

        while(palindorme != 0){
            int remainder = palindorme%10;
              revrese = (revrese*10) + remainder;
            palindorme = palindorme/10;
        }
        if(number == revrese){
            return true;
        }
        return false;
    }
}