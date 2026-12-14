import java.util.ArrayList;

public class Operations{
    public static void main(String args[]){
        //  Define ArrayList
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<String> list1 = new ArrayList<>();
        ArrayList<Boolean> list2 = new ArrayList<>(); 

        // 1. Add Operation in ArrayList
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);

        System.out.println("list is "+list);
        // Another Adding Function
        list.add(2,100); // 2 is a index and 100 is A new Value Adding  

        // 2. Get An Element At index i

        // int element = list.get(2);
        // System.out.println("Element  at index i=2 is:  "+element);

        // 3. Remove Element 
        // list.remove(3);
        // System.out.println("After Remove Indx 3rd element "+list);

        // 4. Set Element At Index i 
        list.set(3, 10);
        System.out.println("After set a new Element The List is "+list);

        // 5. Constains Element (if Element is Exist in the list the true otherwise false)
        System.out.println(list.contains(5)); // > This Give True 

        System.out.println(list.contains(20)); // > This Give False
        

        // Size of ArrayList 
        list.size();

        for(int i=0; i<list.size(); i++){
            System.out.print(list.get(i)+ " ");
        }
        System.out.println();

    }
}