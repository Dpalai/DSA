package DSA.arrays;

import java.util.Scanner;

public class SecondLargestElement {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements of the Array : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int large =arr[0];
        for(int i=0;i<n;i++){
            if(arr[i] > large){
                large = arr[i];
            }
        }
        int secLarge=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i] < large && arr[i] > secLarge){
                secLarge = arr[i];
            }
        }
        if(secLarge == Integer.MIN_VALUE){
            System.out.println("Second largest element does not exist");
        }else{
            System.out.println("Second largest element is: " + secLarge);
        }
        sc.close();
    }
}

//          OR (Single Traversal methode)
/*

int large = Integer.MIN_VALUE;
int secLarge = Integer.MIN_VALUE;

for(int i=0;i<n;i++){
    if(arr[i] > large){
        secLarge = large;
        large = arr[i];
    }else if(arr[i] < large && arr[i] > secLarge){
        secLarge=arr[i];
    }
}
   
*/