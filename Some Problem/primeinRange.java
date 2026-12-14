// import java.util.*;

public class primeinRange {


    public static boolean isPrime(int n) {

    if( n == 2){
        return true;
    }

       for( int i = 2; i<= Math.sqrt(n); i++){  
            //  boolean isPrime = true;
            if (n % 2 == 0){
                return false;
            }
       }

       return true;
    }

    public static void primRange(int n){

       for(int i =2 ; i<=n;i++){
        if(isPrime(i)){
            System.out.print("  " +i);
        }
       }
       System.out.println();

    }

    public static void main(String args[]){

     primRange(50);

    }
}
    
