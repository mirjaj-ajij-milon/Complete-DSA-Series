import java.util.ArrayList;
import java.util.Collections;

public class Sorting {
    public static void main(String args[]){
        ArrayList<Integer>list = new ArrayList<>();
        list.add(4);
        list.add(6);
        list.add(8);
        list.add(32);
        list.add(4);
        list.add(78);
        list.add(21);
        list.add(14);
        list.add(1);

        System.out.println("Before Sorting : " +list);
        Collections.sort(list);
        System.out.println("After Sorting : "+list);
        Collections.sort(list,Collections.reverseOrder());
        System.out.println("After sorting in Assending order : "+list);

    }
}