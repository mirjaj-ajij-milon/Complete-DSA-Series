public class decTobine {

    public static void decTobine(int n){
        int myNumber = n;
         int pow = 0;
        int  bineNum =0;

        while(n>0){
          int rem = n%2;
          bineNum = bineNum + (rem * (int) Math.pow(10, pow));
          pow++;
          n = n/2;
        }
        
        System.out.println("The Binary Number of this  " + myNumber + "  decimal number is  : = " + bineNum);


     }


    public static void main(String args[]){

    decTobine(39);

    }
    
}
