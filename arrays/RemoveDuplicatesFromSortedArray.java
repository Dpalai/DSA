package DSA.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array : ");
        int n= sc.nextInt();
       
            int arr[] = new int[n];
            System.out.println("Enter the Elements of Array : ");
            for(int i=0;i<n;i++){
                arr[i] = sc.nextInt();
            }
        int count = n;

        for (int i = 1; i < count; i++) {
            boolean duplicate = false;

            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                for (int l = i; l < count - 1; l++) {
                    arr[l] = arr[l + 1];
                }

                count--;
                i--;
            }
        }                  // tc = O(n^2),sc=O(1)

        System.out.println("Unique elements: " + count);
        System.out.println(Arrays.toString(Arrays.copyOf(arr, count)));
    }
}
/*
OPTIMAL APPROACH - Using TWO POiNTER(as per que. Sorted Array so duplicate is adjacent) 

[tc = O(n),sc = O(1)]

int i = 0;

for (int j = 1; j < n; j++) {
    if (arr[j] != arr[i]) {
        i++;
        arr[i] = arr[j];
    }
}

int count = i + 1;

System.out.println("Unique elements: " + count);
System.out.println(Arrays.toString(Arrays.copyOf(arr, count)));

*/
