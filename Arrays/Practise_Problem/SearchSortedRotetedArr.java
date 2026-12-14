package Practise_Problem;

public class SearchSortedRotetedArr {

    public static int search(int arr[], int target) {
        int n = arr.length;
        int left = 0;
        int right = n - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if(arr[mid] > arr[right]){
                left  = mid+1;
            }else{
                right = mid;
            }
        }

        int shift = right; // Because the loop end left == right

        left = 0;
        right = n-1;

        while(left <= right){
            int mid = left + (right - left)/2;
            int realMid = (mid + shift) % n;

            if(arr[realMid] == target){
                return realMid;
            }else if(arr[realMid] > target){
                right = mid-1;
            }else{
                left = mid+1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int arr[] = { 7, 6, 4, 3, 1 };
        int target = 1;
        System.out.println(search(arr, target));

    }
}
