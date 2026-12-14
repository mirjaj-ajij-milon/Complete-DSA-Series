

public class problem3{ 
    public static int Search(int arr[],int si, int tar,int ei){ 
        if(si > ei){
            return -1;
        }
        int mid  = si+(ei - si)/2;
        // Element Found at mid 
        if(arr[mid] == tar){
            return  mid;
        }
        // Mid on L1 
        if(arr[si] <= arr[mid]){ 
            // case a: lefi part
            if(arr[si] <= tar && tar <= arr[mid]){ 
                return Search(arr, si, tar, mid -1);
            }else{ //  Case b: Right part on L1
               return Search(arr, mid + 1, tar, ei);
            }
        }
        // Mid on L2
        else{ 
            // Case c : Right Part
            if(arr[mid] <= tar && tar <= arr[ei]){
                return Search(arr, mid+1, tar, ei);
            }
            else{ // Case d: Left Part
                return Search(arr, si, tar, mid-1);
            }
        }
    }
    public static void main(String args[]){
        int arr[] = {4,5,6,7,0,1,2};
        int target = 2; 
        int Result = Search(arr, 0,target, arr.length-1);
        if(Result == -1){
            System.out.println("The Given Element Is Not Exiest In An Array");
        }
        else{
            System.out.println(  " The Element Found At Index is = "+ Result);
        }
    }
}