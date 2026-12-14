import java.util.*;

public class binTodec{
   



    public static void binTodec(int BinNum){
        int myNum = BinNum;

        int pow = 0;
        int decNum = 0;

        while (BinNum>0) {
           int lastD = BinNum %10;

         decNum = decNum +  (lastD*(int) Math.pow(2, pow));
           pow++;

           BinNum = BinNum/10;
            
        }

        System.out.println("Decimal of this binary number " + myNum + " is = " + decNum);
    }
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);

    System.out.println(" Enter the binary Number :  ");
   int a = sc.nextInt();

    binTodec(a);



    }

    
}