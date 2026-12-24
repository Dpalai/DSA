package DSA.mixed_practice.sliding_window;

import java.util.Scanner;


public class MinimumSizeSubArraySumLength {

    static int minSubArrayLen(int arr[],int target){
        int left =0;
        long sum =0;
        int minLength = Integer.MAX_VALUE;

        for(int right=0;right<arr.length;right++){
            sum = sum + arr[right];

            while(sum >= target){
                minLength = Math.min(minLength , right-left+1);

                sum = sum - arr[left];
                left++;
            }
        }
        if(minLength == Integer.MAX_VALUE){
            return 0;
        }else{
            return minLength;
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of Array : ");
        int n=sc.nextInt();
        if(n>0){
            int arr[] = new int[n];
            System.out.println("Entr the elements of Array : ");
            for(int i=0;i<n;i++){
                arr[i] = sc.nextInt();
            }
            System.out.println("Enter the target Sum : ");
            int target = sc.nextInt();
            if(target >0){
                int result = minSubArrayLen(arr,target);
                if(result ==0){
                    System.out.println("Trageted SUm Not present in The Array !");
                }else{
                    System.out.println("Minimum subarray length: "+ result);
                }
            }else{
                System.out.println("Enter A positive Target !");
            }
        }else{

            System.out.println("Enter A valid array size !");
        }
        sc.close();
    }
}
