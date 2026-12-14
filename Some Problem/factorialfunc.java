import java.util.*;
public class factorialfunc{
        public static int  factorial(int number ){
           int f=1;
            for(int i=1;i<=number;i++){
                f=f*i;
            }

           
          return f;
           
            
        }
   
    public static void main( String args[]){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number ");
        int a = sc.nextInt();

        // System.out.println("Enter the second number :");
        // int b = sc.nextInt();

       double f = factorial(a);
       System.out.println("the Factorial :" +f);


      
      
    }
}