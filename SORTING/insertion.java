
public class insertion{

    public static void sorting(int arr[]) {
        for(int i = 1; i<arr.length; i++){
            int current = arr[i];
            int previous = i-1;
            // find the correct possition to insert
            while(previous >= 0 && arr[previous] > current){
                arr[previous+1] = arr[previous];
                previous--;
            }
            
            // Insertion
                arr[previous+1] = current;
        }
        
    }
    public static void printarray(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print( arr[i]+ " ");
        }
        System.out.println();
    }
    public static void main(String args[]){

        int arr[] = {5,4,1,3,2};
        sorting(arr);
        printarray(arr);
    }
}