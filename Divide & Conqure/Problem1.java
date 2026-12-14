

public class Problem1{ 
    //  MergSort Problem Code
    public static void printArry(int arr[]){
        for(int i = 0;i<arr.length;i++){
            System.out.print( arr[i]+" ");
        } 
        System.out.println();
    }
    public static void mergSort(int arr[],int si, int ei){ 
        if(si >= ei){
            return;
        }
        int mid = si +(ei - si)/2; 

        mergSort(arr, si, mid); // For left part

        mergSort(arr, mid+1, ei); // For right part

        merg(arr, si, ei, mid); // Merg two Part (Left + right)
    } 
    //  For marge two Sorted part(left and right)
    public static void merg(int arr[], int si, int ei, int mid){ 

        int temp[] = new int[ei - si +1]; // Temp Array to store Margd part

        int i = si; //Iterator for left part
        int j = mid+1; // Iterator For Right part
        int k = 0; // Iterator for Temp arr[] 

        while(i <= mid && j<=ei){
            if(arr[i] < arr[j]){
                temp[k] = arr[i]; 
                i++;
            } else{
                temp[k] = arr[j];
                j++;
            } 
            k++;
        } 
        while(i <= mid){
            temp[k++] = arr[i++]; // Over element of left part stored id temp[]
        }
        while(j <= ei){
            temp[k++] = arr[j++]; // Over element of right part stored id temp[]
        }

        // Copy temp[] -> Original arr[] 
        for(k = 0, i=si; k<temp.length; k++, i++){
            arr[i] = temp[k];
        }
    }

    public static void main(String args[]){
        int arr[] = {6,3,9,5,2,8,-4};
        mergSort(arr, 0, arr.length -1);
        printArry(arr);
        System.out.println();
    }
}