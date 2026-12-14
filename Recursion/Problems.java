

public class Problems{ 
    // Problem 1 print Decrising order number 
    public static void printDec(int n){
        if(n == 1){
            System.out.println(n);
            return;
        }

        System.out.println(n+" ");
        printDec(n-1);
    }

    //  Problem 2 Print incrising order number 
    public static void printInc(int n){
        if(n == 1){
            System.out.println(n+" ");
            return;
        }

        printInc(n-1);
        System.out.println(n+" ");
    }

    // problem 3 Print Factorial on a number
    public static int fact(int n){ 
        if(n == 0){
            return 1;
        }

        int FactNm1 = fact(n-1);
        int FactN = n*FactNm1;

        return FactN;
    } 

    // Problem 4: Print The Sum oif First N Natural numbers 
    public static int printNaturalSum(int n){
        if(n == 1){
            return 1;
        }
        int SumNm1 = printNaturalSum(n-1);
        int SumN = n + SumNm1;

        return SumN;
    }

    //  Problem 5: Print Fibonacci Number nth.
    public static int Fibonacci(int n){
        if(n == 0){
            return 0;
        }
        if(n == 1){
            return 1;
        }

        int FibNm1 = Fibonacci(n-1);
        int FibNm2 = Fibonacci(n-2);

        int FibN = FibNm1 + FibNm2;

        return FibN;
    }

    // Problem 6: Check the Given Array Is Sorted or Not ?
    public static boolean isSorted(int arr[],int i){ 
        if(i == arr.length -1){
            return true;
        }

        if(arr[i] > arr[i+1]){
            return false;
        }

        return isSorted(arr, i + 1);
    } 
    //  Problem 7 : Find The First Occurence of an Element in An array 

    public static int firstOccurence(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        } 
        if(arr[i] == key){
            return i;
        } 
        return firstOccurence(arr, key, i + 1);
    } 

    // Problem 8: Find The Last Occurence Of an Element in an array?
    public static int LastOccrence(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        } 
        int isFound = LastOccrence(arr, key, i+1);
        if(isFound == -1 && arr[i] == key){
            return i;
        }
        return isFound;
    } 
    //  Problem 9: Print x to the Power n? 
    public static int power(int x, int n){
        if(n == 1){
            return x;
        }

        // int powXm1 = power(x, n -1);
        // int powXtoPn = x * powXm1;

        return x * power(x, n-1); 

    } 
    
    // Problem 10:  Optimized Code For Calculate X to the power n ? 
    public static double Optimzpow(double  x, int n){
        if(n == 0){
            return 1;
        }
        double halfpow = Optimzpow(x, n/2);
        double halfpowSq = halfpow*halfpow;

        if(n%2 != 0){
            halfpowSq = x*halfpowSq;
        }
        return halfpowSq;
    } 
    //  Problem 11: Tiling Problem? 
     public static int tilingProblem(int n){  // We Know That 2 x n (Size of Floor), 2 always Know That's the parameter only n 
        if(n == 0 || n == 1){
            return 1;
        } 
        // // vertically 1st Choice
        // int vertWays = tilingProblem(n-1);
        // //  Horizentally 
        // int HorizzonWays = tilingProblem(n-2);
        // int totalWays = vertWays + HorizzonWays;

        return tilingProblem(n-1) + tilingProblem(n-2);
     }

    // Problem 12: Remove Duplicate From a String? 
    
    public static void RemoveDuplicate(String str,int idx,StringBuilder newString,boolean track[]){
        if(idx == str.length()){
            System.out.println(newString);
            return;
        }
        char currentChar = str.charAt(idx);
        if(track[currentChar - 'a'] == true){
            RemoveDuplicate(str, idx + 1, newString, track);
        }else{
            track[currentChar - 'a'] = true;
            RemoveDuplicate(str, idx+1, newString.append(currentChar), track);
        }
    } 

    // Problem 13: Friend Pairing Problem? 
    public static int friendPairing(int n){ 

        if(n == 1 || n == 2){
            return n;
        } 
        // // Choice Single
        // int fnm1 = FrindPairing(n - 1);
        // // Choice Pairing
        // int PairingWays = (n - 1);
        // int fnm2 = FrindPairing(n - 2);
        // int totalWays = fnm1 + PairingWays + fnm2;
        // return totalWays;
        
        return friendPairing(n-1) + (n-1)*friendPairing(n-2);
    }
   public static void main(String[] args) { 
       int n = -2;
       System.out.println(Optimzpow(2, n));

   }
}