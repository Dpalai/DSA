package DSA.mixed_practice.binary_search;

import java.util.Scanner;

public class lastOccuranceInSortedArray {

    static int lastOccurance(int[] arr,int target){
        int low = 0;
        int high = arr.length;

        while (low < high){ //Using Uppaer bound
            int mid = low + (high - low)/2;

            if(arr[mid] > target){
                high = mid;
            }else{
                low = mid+1;
            }
        }
        if( low > 0 && arr[low - 1] == target){
            return low-1;// last occurabce = Upperbound - 1;
        }

        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the the size of Array : ");
        int n = sc.nextInt();
        System.out.println("Enetr the Elemnts of Array : ");
        int arr[] = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the target Element : ");
        int target = sc.nextInt();

        int result = lastOccurance(arr,target);
        System.out.println("Last Occuurance of the target value is : "+result);
        sc.close();
    }
}

/*

Complexity	

Time	                     O(log n)
Auxiliary space         	 O(1)



Problem	                        Technique

Find target	Normal              Binary Search
First occurrence	            Lower Bound
Last occurrence	                Upper Bound - 1
Count occurrences	            Upper Bound - Lower Bound
*/
