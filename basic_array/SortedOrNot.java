package DSA.basic_array;

import java.util.Scanner;

public class SortedOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array : ");
        int n= sc.nextInt();
        if(n>0){
            int arr[]=new int[n];
            System.out.println("Enter the elements of Array : ");
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }

            boolean sorted = true;

            for (int i = 0; i < n - 1; i++) {
                if (arr[i] > arr[i + 1]) {
                    sorted = false;
                    break;
                }
            }

            if (sorted) {
                System.out.println("Array is sorted");
            } else {
                System.out.println("Array is not sorted");
            }
        }else{
            System.out.println("Enter the Array size grater than zero");
        }
        sc.close();
    }
}
