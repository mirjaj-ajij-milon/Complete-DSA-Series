
import java.util.*;

public class indianCoin {

    public static void main(String args[]) {
        Integer notes[] = {1, 2, 5, 10, 20, 50, 100, 500, 2000};
        int amount = 590;

        Arrays.sort(notes, Comparator.reverseOrder());
        ArrayList<Integer> walet = new ArrayList<>();
        int countNotes = 0;

        for (int i = 0; i < notes.length; i++) {
            if (amount >= notes[i]) {
                while (amount >= notes[i]) {
                    countNotes++;
                    amount -= notes[i];
                    walet.add(notes[i]);
                }
            }
        }

        System.out.println("The total number of notes and coin : " + countNotes);

        for (int i = 0; i < walet.size(); i++) {
            System.out.print(walet.get(i) + " ");
        }

    }
}
