
import java.util.*;

public class HeapFuncs {

    public static class Heap {

        ArrayList<Integer> arr = new ArrayList<>();

        public void add(int val) {

            arr.add(val);
            int x = arr.size() - 1; // last element index ;
            int parent = (x - 1) / 2;

            // if you want to make max heap then change < to >
            while (arr.get(x) < arr.get(parent)) { // O(log n) // parent is greter then child then swap
                int temp = arr.get(x);
                arr.set(x, arr.get(parent));
                arr.set(parent, temp);

                x = parent;
                parent = (x - 1) / 2;
            }
        }

        public int peek() {
            return arr.get(0);
        }

        private void heapify(int idx) {
            int left = 2 * idx + 1;
            int right = 2 * idx + 2;
            int minIdx = idx;

            // check the min element of left and minIdx, which is minIdx then update minIdx
            if (left < arr.size() && arr.get(minIdx) > arr.get(left)) { // if you want to make max heap then change > to
                                                                        // <
                minIdx = left;
            }

            // check the min element of right and minIdx, which is minIdx then update minIdx
            if (right < arr.size() && arr.get(minIdx) > arr.get(right)) { // if you want to make max heap then change >
                                                                          // to <
                minIdx = right;
            }

            // if root(idx) is not min then swap and make the root min
            if (minIdx != idx) {
                int temp = arr.get(idx);
                arr.set(idx, arr.get(minIdx));
                arr.set(minIdx, temp);

                heapify(minIdx); // call heapify for minIdx to heapify the tree and fix the heap
            }
        }

        public int remove() {
            int data = arr.get(0);
            // step 1 swap first and last

            int temp = arr.get(0);
            arr.set(0, arr.get(arr.size() - 1));
            arr.set(arr.size() - 1, temp);

            // step 2 remove last element
            arr.remove(arr.size() - 1);

            // step 3 heapify
            heapify(0);
            return data;

        }

        public boolean isEmpty() {
            return arr.size() == 0;
        }

    }

    public static void main(String args[]) {

        Heap heap = new Heap();
        heap.add(80);
        heap.add(20);
        heap.add(50);
        heap.add(40);
        heap.add(100);

        while (!heap.isEmpty()) {
            System.out.print(heap.peek() + " ");
            heap.remove();
        }

    }
}
