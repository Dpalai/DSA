package DSA.sorting;

import java.util.Arrays;
import java.util.Scanner;

public class InsertionSort {

    static void insertionSort(int[] arr,int n){
        for(int i=1;i<n;i++){
           int j= i;
           while(j>0 && arr[j-1] > arr[j]){
            int temp = arr[j];
            arr[j] = arr[j-1];
            arr[j-1] = temp;
            j--;
           }
        }
    }
    public static void main (String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of Array : ");
        int n=sc.nextInt();
        int arr[]= new int[n];
        System.out.println("Enter the elements of Array : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        insertionSort(arr,n);
        System.out.println(Arrays.toString(arr));
    }
}

/*

Time Complexity = bestcase - O(n)
                  Avg and Worst cse - O(n ^ 2)
Space Complexity = O(1)
it is A STABLE sorting technique also INPLACE
   * stable mean the if same elements are there then the sorting order dont change
*/

/*  Shifting Approach Instade of Swapping


static void insertionSort(int[] arr, int n) {
    for (int i = 1; i < n; i++) {

        int key = arr[i];
        int j = i - 1;

        while (j >= 0 && arr[j] > key) {
            arr[j + 1] = arr[j];
            j--;
        }

        arr[j + 1] = key;
    }
}
     */