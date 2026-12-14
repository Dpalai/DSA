package DSA.sorting;

import java.util.Arrays;
import java.util.Scanner;

public class SelectionSort {

    static void selectionSort(int[] arr,int n){
        for(int i=0;i<n-1;i++){
            int min = i;
            for(int j=i+1;j<=n-1;j++){
                if(arr[j] < arr[min]){
                        min=j;
                }
            }
            if(min != i){
                int temp =arr[min];
                arr[min] =arr[i];
                arr[i] = temp;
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

        selectionSort(arr,n);
        System.out.println(Arrays.toString(arr));
    }
}
