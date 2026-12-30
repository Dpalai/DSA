package DSA.mixed_practice.binary_search;

import java.util.Scanner;

public class SearchInRotatedSortedArray {

    static int targetLocation(int[] arr, int target){
        int low= 0;
        int high = arr.length-1;

        while(low <= high){
            int mid = low + (high - low)/2;

            if(target == arr[mid]){
                return mid ;
            }

            if(arr[low] <= arr[mid]){
                if( target < arr[mid] && target >= arr[low]){
                    high = mid -1;
                }else{
                    low = mid + 1;
                }
            }else{
                if(target > arr[mid] && target <= arr[high]){
                    low = mid+1;
                }else{
                    high = mid - 1;
                }
            }

        }

        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array :");
        int n = sc.nextInt();
        System.out.println("Enter the elements of the Roatated sorted Array : ");
        int arr[] = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the Target element : ");
        int target = sc.nextInt();

        int result = targetLocation(arr,target);
        System.out.println("The position of target elemnt is : " + result);
        sc.close();
    }
}


/*

Complexity	

Time	            O(logn)
Auxiliary space	    O(1)

*/