package DSA.mixed_practice.prefixsum;

import java.util.HashMap;
import java.util.Scanner;

public class SubarrySumEqualsK {

    static int subarraySum(int arr[] , int k){
        HashMap <Long,Integer> map = new HashMap<>();

        map.put(0L, 1);

        long currentSum = 0;
        int count = 0;

        for(int i= 0;i<arr.length;i++){
            currentSum = currentSum + arr[i];

            long remaining = currentSum - k;

            if(map.containsKey(remaining)){
                count = count + map.get(remaining);
            }

            map.put(currentSum,map.getOrDefault(currentSum, 0) + 1);
        }

        return count;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array : ");
        int n = sc.nextInt();

        if(n <= 0){
            System.out.println("Invalid Array Size !");
            sc.close();
            return;
        }

        System.out.println("Enetr the elements of the Array : ");
        int arr[] = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("enter the Target sum : ");
        int k = sc.nextInt();

        int result = subarraySum(arr,k);

        System.out.println("Number of Subarray present : " + result);
        sc.close();
    }
}


/*
                     	                Time	Auxiliary space
Brute force            	                O(n²)	O(1)
Your Prefix Sum + HashMap	            O(n) 	O(n)

*/