public class main{  
    // Practice Problem 1: Fine All Occeunce In an Array?
    public static void findAllOcc(int arr[], int key, int i){ 
        if(i == arr.length){
            return;
        }
        if(arr[i] == key){
            System.out.println(i+ " ");
        }
        findAllOcc(arr, key, i+1);
    }
    public static void main(String args[]){ 
        int arr[] = {1,2,3,5,4,2,6,5,2,3,2};
        int key = 2;
        findAllOcc(arr, key, 0);
        System.out.println();
    }
}