import java.util.ArrayList;
public class MostWater { 

    // Brute Force Solution 
    public static int StoreWater(ArrayList<Integer>hight) {  // Brute Force Aporatch  TC => O(n Squre )
        int maxWater = 0;
        for(int i=0; i<hight.size(); i++){ 
            for(int j=i+1; j<hight.size(); j++){
                int Hight = Math.min(hight.get(i), hight.get(j));
                int width = j-1;
                int TotalWater = Hight*width;
                maxWater = Math.max(maxWater, TotalWater);
            }
        }
        return maxWater;
    } 

    // Optimize Solution 
    public static int StoreWater2(ArrayList<Integer>hight){ // Two Pointer Apporatch and TC => O(n)
        int maxWater = 0;
        int lp=0;
        int rp=hight.size()-1;

        while(lp<rp){
            // Calculate water 
            int Hight = Math.min(hight.get(lp), hight.get(rp));
            int width = rp - lp;
            int currentWater = Hight * width;
            maxWater = Math.max(maxWater, currentWater);

            // Upgrate Pointers
            // Jo Height Small hoga usko karna hai update 
            if(hight.get(lp) < hight.get(rp)){
                lp++;
            }else{
                rp--;
            }
        }
        return maxWater;
    }
    public static void main(String args[]){
        ArrayList<Integer>hight = new ArrayList<>();
        hight.add(1);
        hight.add(8);
        hight.add(6);
        hight.add(2);
        hight.add(5);
        hight.add(4);
        hight.add(8);
        hight.add(3);
        hight.add(7);
        System.out.println(StoreWater(hight));
    }
}