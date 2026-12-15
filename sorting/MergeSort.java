package DSA.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class MergeSort {

    static void ms(int[] arr ,int low,int high){
        if(low == high){
            return;
        }
        int mid = (low+high)/2;
        ms(arr,low,mid);
        ms(arr,mid+1,high);
        merge(arr,low,mid,high);
    }
    static void merge(int[] arr,int low,int mid,int high){
        int left = low;
        int right = mid+1;

        ArrayList<Integer> temp = new ArrayList<>();
        while(left <= mid && right <= high){
            if(arr[left] <= arr[right]){
                temp.add(arr[left]);
                left++;
            }else{
                temp.add(arr[right]);
                right++;
            }
        }
        while(left <= mid){
            temp.add(arr[left]);
            left++;
        }
        while(right <= high){
            temp.add(arr[right]);
            right++;
        }

        for(int i =low;i<=high;i++){
            arr[i] = temp.get(i - low);
        }

    }
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array : ");
        int n = sc.nextInt();
        int arr[] =new int[n];
        System.out.println("Enter the elements of Array : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int low = 0;
        int high = n-1;
        ms(arr , low, high);
        System.out.println(Arrays.toString(arr));
        sc.close();

    }
}

/*

Time Complexity = O(nlogn)
Space Complexity = O(n)
it is A STABLE sorting technique but not INPLACE
  * stable mean the if same elements are there then the sorting order dont change
*/
