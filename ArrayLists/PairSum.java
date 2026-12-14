import java.util.ArrayList;

public class PairSum { 
/*
 * if (lp-Num + rp-num) == target the Solutuion Finded
 * if (lp-Num + rp-num) is more then Target then lp update and lp ++
 * if (pl-num + rp-num) is less then target  then rp update and rp--
 * Tc = O(n)
 */
    public static boolean PairSum1 (ArrayList<Integer> list, int target) {  // Two Pointer Apporatch And Optimized Code 
        int n = list.size();  
        int Lp = 0;
        int Rp = n-1;

        while(Lp != Rp){
            // case i 
            if(list.get(Lp) + list.get(Rp) == target){
                return true;
            }
            else if(list.get(Lp) + list.get(Rp) < target){
                Lp ++;
            } else{
                Rp--;
            }
        }
        return false;
    }
   public static boolean  printPairSum(ArrayList<Integer> list, int target){ // Brute Force Code And The Tc = O(n^2)
    int n = list.size();
    for(int i=0; i<n; i++){
        for(int j=i+1; j<n; j++){
            if(list.get(i) + list.get(j) == target){
                return true;
            }
        }
    }
    return false;
   }
    public static void main(String args[]){
        ArrayList<Integer> list  = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        
        int target = 155;
        System.out.println(PairSum1(list, target));
    }
}