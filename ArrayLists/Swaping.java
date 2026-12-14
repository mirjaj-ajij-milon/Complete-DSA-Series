import java.util.ArrayList;

public  class Swaping { 

    public static void Swap(ArrayList<Integer> list , int idx1, int idx3){
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx3));
        list.set(idx3, temp);
    }
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(2);
        list.add(6);
        list.add(4);
        list.add(8);
        System.out.println(list);
        int idx1 = 1, idx3 = 3;
        Swap(list, idx1, idx3);
        System.out.println("After Swaping The list is : " +list);
    }
}