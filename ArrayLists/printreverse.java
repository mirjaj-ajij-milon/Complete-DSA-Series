import java.util.ArrayList;

public class printreverse { 
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        System.out.println(list);
        System.out.println("After Reverse the Element : ");
        for(int i=list.size()-1; i>=0; i--){  // TC => O(n)
           
            System.out.print(list.get(i)+ " ");
        }
        System.out.println();
        

    }
}