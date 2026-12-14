import java.util.ArrayList;

public class PairSum2 { 
    public static boolean printPairSum(ArrayList<Integer>list, int target){ 
        int bp = -1; // bp = Breaking point
        int n = list.size();
        for(int i=0; i<n; i++){
            if(list.get(i) > list.get(i+1)){
                bp = i;
                break;
            }
        }
       
        int lp = bp+1; // Smallest number 
        int rp = bp; // Leargest number 
        while(lp != rp){ 
            // Case1 
            if(list.get(lp) + list.get(rp) == target) {
                return true;
            } else if(list.get(lp) + list.get(rp) > target){
                lp = (lp + 1) % n;
            } else {
                rp = (n+rp-1) % n;
            }
        }
        return true;
    }






    // This Is A brute Force Apporatch and TC => O(n^2)
    // public static boolean PrintPairSum(ArrayList<Integer> list, int target) { 
    //     int n = list.size();
    //     for(int i=0; i<n; i++) {
    //        for(int j=i+1; j<n; j++){ 
    //            if(list.get(i) + list.get(j) == target){
    //             return true;
    //            }
    //        }
    //     }
    //     return false;
    // }
    public static void main (String args[]){ 
        ArrayList<Integer> list = new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(7);
        list.add(10);
        list.add(11);
        
        int target = 16;
        System.out.println(printPairSum(list, target));
    }
}