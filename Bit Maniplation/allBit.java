import java.util.*;
public class allBit{
    public static void oddorevan(int n){
        int bitmass = 1;

        if((n & bitmass) == 0){
          System.out.println("The number is a evan number");
        }
        else{
            System.out.println("the number is odd number ");
        }
    }

    public static int getIthbit(int n,int i){
        int bitmask = n<<i;
        // int result =0;
        if ((n&bitmask) == 0){
         return 0;
        }
        else{
            return 1;
        }
    }

    public static int setIthbit(int n,int i){
        int bitmask = 1<<i;

        return n|bitmask;
    }


    public static int clearIthbit(int n,int i){
        int bitmask = ~(1<<i);

        return n&bitmask;
    }

    public static int ClearlastIthBit(int n,int i){
        int bitmask = ~(0)<<i;

        return n&bitmask;
    }

    public static int UpdateIthBit(int n,int i,int newBit){
       
        if(newBit == 0){
          return clearIthbit(n, i);
        }
        else{
           setIthbit(n, i);
        }
       return newBit;
    }

    public static int clearinRange(int n,int i,int j){
        int a = (~0)<<(j+1);
        int b = (1<<i)-1;
        int bitmask = a|b;

        return n & bitmask;
    }

    // Q1. Find Any Number is power of 2 or not
    public static boolean  FindNpowofTwo(int n){
       
        return(n&(n-1)) == 0;
    }

    // Q2.Count Set Bit 
    public static int countSetBit(int n){
        int count = 0;
        while(n>0){
            if((n&1) != 0){  // Check the LSB , If lsb is not 0 then count upgrade
                count++;
            }
            n = n>>1;
        }
        return count;
    }

    //Fast Exponaintion Claculation 
    public static int FastExpo(int n,int pow){
        int ans = 1;
        while(pow > 0){
            if((n&1) != 0){  //Check the LSB
                ans=ans*n;
            }
            n =n*n;
            pow = pow>>1;
        }
        return ans;
    }

  

 
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number  = ");
        int x = sc.nextInt();
        System.out.println("Enter the second number = ");
        int y =sc.nextInt();

        x = x^y;
        y = x^y;
        x = x^y;

        System.out.println("After Swaping the First number = " + x + " "+ "And the second number = " +y);
        sc.close();

    // Swaping Two Number Without using Thired var


       

    //    System.out.println("The Fast Expo Is = "+FastExpo(5, 3)); 

    // System.out.println("The Total Number Of Set Bit Is = "+countSetBit(7));    

    // System.out.println(  FindNpowofTwo(165));

    // System.out.println(   " After the clearence = "+ clearinRange(2515, 2, 7));   

    // System.out.println("The update ith bit = " + UpdateIthBit(15, 2, 3));

    // System.out.println(ClearlastIthBit(15, 2));
         
    // System.out.println( clearIthbit(10, 2));

    // int result =  getIthbit(5, 2);
    //     if(result == 0){
    //     System.out.println("The number is equal to Zero = " +result);
    // }
    // else{
    //     System.out.println("the number is not equal to zero = " +result);
    // }
     
    }
}
  
