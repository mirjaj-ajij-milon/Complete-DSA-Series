import java.util.ArrayList;

public class FindMax{
    public static void main(String args[]){ 
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(5);
        list.add(7);
        list.add(6);
        list.add(9);
        list.add(44);
        list.add(52);

        int max = Integer.MIN_VALUE; 
        for(int i=0; i<list.size(); i++){   // Tc => O(n)
            // if(max < list.get(i)){
            //     max = list.get(i);
            // } 
            max = Math.max(max, list.get(i));
        }
        System.out.println("The Max Number is = "+ max);



    }
}