package DSA.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class MoveZerosToEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array : ");
        int n= sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the Elements of Array : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
            //Two pointer Approach

            
        int j = -1;
        for(int i=0;i<n;i++){
            if(arr[i] == 0){
                j=i;
                break;
            }
        }
        if(j==-1){
            System.out.println("The Rotated Array(no zeros found) is : " +Arrays.toString(arr));
            return;
        }
        for(int i=j+1;i<n;i++){
            if(arr[i] != 0){
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                j++;
            }
        }

        
        System.out.println("The Rotated Array(After all zeros to end) is : " +Arrays.toString(arr));
        sc.close();
    }
}

/*  My Initial Approach :

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array : ");
        int n= sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the Elements of Array : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        int x = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[x];
                arr[x] = temp;
                x++;
            }
        }
        
        System.out.println("The Rotated Array is : " +Arrays.toString(arr));
        sc.close();
    }
        */
