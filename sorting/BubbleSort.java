package DSA.sorting;

import java.util.Arrays;
import java.util.Scanner;

public class BubbleSort {

    static void bubbleSort(int[] arr , int n){
        for(int i=0;i<n-1;i++){
            int swapdone = 0;
            for(int j=0;j<n-(i+1);j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = temp;
                    swapdone=1;
                    
                }
            }
            if(swapdone == 0){
                break;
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

        bubbleSort(arr,n);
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