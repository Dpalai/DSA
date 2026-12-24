package DSA.mixed_practice.two_pointers;

import java.util.Scanner;

public class RemoveDuplicateFromSortedArray {

    static int removeDuplicate(int arr[]){
        int left =0;
        int right=1;
        int count=1;
        while(right<arr.length){

            if(arr[left] != arr[right]){
                left++;
                arr[left] = arr[right];
                count++;
            }
            right++;
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Length of Arrays : ");
        int n=sc.nextInt();
        if(n>0){
            System.out.println("Enter teh Elemnts of Sorted Array : ");
            int arr[]=new int[n];
            for(int i=0;i<n;i++){
                arr[i] = sc.nextInt();
            }
            int result = removeDuplicate(arr);
            System.out.println(result + " unique elemnts in the Array");
        }else{
            System.out.println("Enter A valid size of Array");
        }
        sc.close();
    }
}

/*  ANOTHER APPROACH

package DSA.mixed_practice.two_pointers;

import java.util.Scanner;

public class RemoveDuplicateFromSortedArray {

    static int removeDuplicate(int arr[]) {

        if(arr.length == 0) {
            return 0;
        }

        int i = 0;

        for(int j = 1; j < arr.length; j++) {

            if(arr[i] != arr[j]) {
                i++;
                arr[i] = arr[j];
            }
        }

        return i + 1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of Array:");
        int n = sc.nextInt();

        if(n > 0) {

            int arr[] = new int[n];

            System.out.println("Enter sorted elements:");

            for(int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int count = removeDuplicate(arr);

            System.out.println("Number of unique elements: " + count);

            System.out.println("Array after removing duplicates:");

            for(int i = 0; i < count; i++) {
                System.out.print(arr[i] + " ");
            }

        } else {
            System.out.println("Enter a valid size.");
        }

        sc.close();
    }
}
    
*/
