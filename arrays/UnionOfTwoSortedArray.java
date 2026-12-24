package DSA.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class UnionOfTwoSortedArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of 1st Array : ");
        int n = sc.nextInt();
        int arr1[] = new int[n];
        System.out.println("Enter the Elements of the Array in Ascending order : ");
        for(int i=0;i<n;i++){
            arr1[i] = sc.nextInt();
        }

        System.out.println("Enter the size of 2nd Array : ");
        int m = sc.nextInt();
        int arr2[] = new int[m];
        System.out.println("Enter the Elements of the Array in Ascending order : ");
        for(int i=0;i<m;i++){
            arr2[i] = sc.nextInt();
        }

        int i = 0;
        int j = 0;
        int x = 0;

        int temp[] = new int[n + m];

        while (i < n && j < m) {

            if (arr1[i] < arr2[j]) {

                if (x == 0 || temp[x - 1] != arr1[i]) {
                    temp[x++] = arr1[i];
                }
                i++;

            } else if (arr1[i] > arr2[j]) {

                if (x == 0 || temp[x - 1] != arr2[j]) {
                    temp[x++] = arr2[j];
                }
                j++;

            } else {

                if (x == 0 || temp[x - 1] != arr1[i]) {
                    temp[x++] = arr1[i];
                }
                i++;
                j++;
            }
        }

        while (i < n) {
            if (x == 0 || temp[x - 1] != arr1[i]) {
                temp[x++] = arr1[i];
            }
            i++;
        }

        while (j < m) {
            if (x == 0 || temp[x - 1] != arr2[j]) {
                temp[x++] = arr2[j];
            }
            j++;
        }

        System.out.println("Union: " + Arrays.toString(Arrays.copyOf(temp, x)));

    }
}
