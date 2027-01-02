package DSA.mixed_practice.recursion_backtracking;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {
    static void reverse(int[] arr, int left, int right) {

        // Base case
        if (left >= right) {
            return;
        }

        // Swap elements
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        // Recursive call
        reverse(arr, left + 1, right - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Original Array: " + Arrays.toString(arr));

        reverse(arr, 0, n - 1);

        System.out.println("Reversed Array: " + Arrays.toString(arr));

        sc.close();
    }
}

/*

 Time:              O(n)
 Auxiliary space:   O(n) due to recursive calls.
 Extra array:       O(1), because we reverse the original array in place.

*/
