
public class Bubblesort{

    public static void bubbleSort(int arr[]){
        int n = arr.length;

        for(int i=0; i<n-1; i++){ // i -> is step or turn
            boolean isSwap = false; // this is check of best case when array is already sorted
            for(int j=0; j<n-1-i; j++){ // why n-1-i -> arr[j] and arr[j+1] that's why j run i se kam
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    isSwap = true;
                }
            }

            if(isSwap == false){
                break;
            }
        }
    }

    public static void printarr(int arr[]){
        int n = arr.length;
        for(int i=0;i<n;i++){
            System.out.print( arr[i] +" ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        int arr[] = {2,5,6,3,8,4,1,9};
        bubbleSort(arr);
        printarr(arr);
    }

}


