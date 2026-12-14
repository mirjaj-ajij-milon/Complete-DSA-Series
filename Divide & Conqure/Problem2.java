public class Problem2{ 
    public static void printArray(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    } 
    public static void QuickSort(int arr[], int si, int ei){
        if(si >= ei){
            return;
        } 
        int pIdx = partition(arr,si,ei);
        QuickSort(arr, si, pIdx-1); // Left Part of Pivot 
        QuickSort(arr, pIdx+1, ei); // right part od pivot
    } 
    public static int partition(int arr[], int si, int ei){ 
        int pivot = arr[ei];
        int i = si-1; // To make Place element smaller to pivot 
        
        for(int j=si; j<ei; j++){
            if(arr[j] <= pivot){
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;
        return i;
    }
    public static void main(String args[]){
        int arr[] ={6,3,9,8,2,5,-9,-2};
        QuickSort(arr, 0, arr.length -1);
        printArray(arr);
    }
}