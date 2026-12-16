package DSA.sorting;

import java.util.Arrays;
import java.util.Scanner;

public class QuickSort {
  
    static int partition(int[] arr, int low, int high) {

        int pivot = arr[low];
        int i = low + 1;
        int j = high;

        while (true) {

            while (i <= high && arr[i] <= pivot) {
                i++;
            }

            while (j > low && arr[j] > pivot) {
                j--;
            }

            if (i >= j) {
                break;
            }

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;

        return j;
    }

    static void qs(int[] arr, int low, int high) {

        if (low >= high) {
            return;
        }

        int pivotIndex = partition(arr, low, high);

        qs(arr, low, pivotIndex - 1);
        qs(arr, pivotIndex + 1, high);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elemnts of Array : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int i = 0;
        int j = n-1;
        qs(arr,i,j);
        System.out.println(Arrays.toString(arr));
        sc.close();
    }
}

/*

Time complexity
                Best	O(n log n)
                Average	O(n log n)
                Worst	O(n²) -> when the input Array is already sorted 
Space complexity = O(n)
*/