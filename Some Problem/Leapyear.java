import java.util.*;
public class Leapyear{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Year : ");
        int year = sc.nextInt();

        if(year % 4 ==0){
             
            System.out.println("Not a leap year ");    
            
        }
        else if(year % 100 == 0){
            System.out.println("Then yeaR is leap year ");
        }
        else if (year % 400 ==0){
            System.out.println("Year is leap year");
            
        }
        else {
            System.out.println("Not a leap year");
        }

        
    }
}