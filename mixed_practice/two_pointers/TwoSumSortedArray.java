package DSA.mixed_practice.two_pointers;

import java.util.Scanner;

public class TwoSumSortedArray {

    static boolean twoSum(int arr[],int target){
        int left=0;
        int right=arr.length-1;
        
        while(left < right){
            int sum = arr[left] + arr[right];

            if(sum == target){
                return true;
            }else if(sum < target){
                left++;
            }else{
                right--;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of Array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter the Elemts of Array in Soretd Manner : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the Target Element :");
        int target = sc.nextInt();
        boolean result = twoSum(arr,target);
        System.out.println(result);
        sc.close();
    }
}
