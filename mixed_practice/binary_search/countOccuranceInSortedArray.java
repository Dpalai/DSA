package DSA.mixed_practice.binary_search;

import java.util.Scanner;

public class countOccuranceInSortedArray {

    static int countOccurance(int[] arr, int target){
       int r1 = upperBound(arr,target);
       int r2 = lowerBound(arr,target);
        
        return r1 - r2;
    }

    static int upperBound(int[] arr,int target){
        int low =0;
        int high =arr.length;

        while(low < high){
            int mid = low + (high - low)/2;

            if(arr[mid ] > target){
                high = mid;
            }else{
                low = mid + 1 ;
            }
            
        }

        return low;
    }

    static int lowerBound(int[] arr , int target){
        int low = 0;
        int high = arr.length;

        while(low < high){
            int mid = low + (high - low)/2;

            if(arr[mid] >= target){
                high = mid;
            }else{
                low = mid+1;
            }
            
        }
        return low;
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

        int result = countOccurance(arr,target);
        System.out.println("Occuurance count  of the target value is : "+result);
        sc.close();
    }
}
