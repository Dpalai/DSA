package DSA.mixed_practice.sliding_window;

import java.util.Scanner;

public class MaximumSumOfKSubArray {

    static long maxSumOFSubArray(int arr[],int k){
        
        long sum = 0;
        for(int i=0;i<k;i++){
            sum += arr[i];
        }
        long maxSum = sum;

        for(int i=k;i<arr.length;i++){
            sum = sum - arr[i-k] + arr[i];
            maxSum = Math.max(maxSum,sum);
        }
        return maxSum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Length of Arrays : ");
        int n=sc.nextInt();
        if(n>0){

            System.out.println("Enter the Elemnts of Array : ");
            int arr[]=new int[n];
            for(int i=0;i<n;i++){
                arr[i] = sc.nextInt();
            }

            System.out.println("Enter the Size of the sliding window : ");
            int k = sc.nextInt();
            if(k<=0 || k>arr.length){
                System.out.println("Enter valid window size !");
                
            }else{

                long result = maxSumOFSubArray(arr,k);
                System.out.println("Maximum sum of SubArray is : "+ result);
            }

        }else{
            System.out.println("Enter A valid size of Array");
        }
        sc.close();
    }
}



/*

Complexity : 

First window calculation	O(k)
Sliding window          	O(n-k)
Total time	                O(n)
Extra space	                O(1)

*/
