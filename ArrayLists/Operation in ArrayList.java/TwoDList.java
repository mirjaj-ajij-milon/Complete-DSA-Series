import java.util.ArrayList;

public class TwoDList {
    public static void main(String args[]){ 
        ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
        ArrayList<Integer>list1 = new ArrayList<>();
        ArrayList<Integer>list2 = new ArrayList<>();
        ArrayList<Integer>list3 = new ArrayList<>();
        ArrayList<Integer>list4 = new ArrayList<>();
        ArrayList<Integer>list5 = new ArrayList<>();
        ArrayList<Integer>list6 = new ArrayList<>();

        for(int i=1; i<=10; i++){
            list1.add(i*1);
            list2.add(i*2);
            list3.add(i*3);
            list4.add(i*4);
            list5.add(i*5);
            list6.add(i*6);
        }

        mainList.add(list1);
        mainList.add(list2);
        mainList.add(list3);
        mainList.add(list4);
        mainList.add(list5);
        mainList.add(list6);
        
        System.out.println(mainList);

        // For Print All Value In the List
        for(int i=0; i<mainList.size(); i++){
            ArrayList<Integer>cuuArrayList = mainList.get(i);
            for(int j=0; j<cuuArrayList.size(); j++){
                System.out.print(cuuArrayList.get(j)+ " ");
            }
            System.out.println();
        }

    }
}