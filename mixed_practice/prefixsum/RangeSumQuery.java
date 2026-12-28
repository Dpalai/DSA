package DSA.mixed_practice.prefixsum;

import java.util.Scanner;
// leet code 303
public class RangeSumQuery {

    static int[] prefixSum(int[] arr){
        int m = arr.length;
        int preSum[] = new int[m];

        if(m == 0 ){
            return preSum;
        }

        preSum[0] = arr[0];

        for(int i=1;i<m;i++){
            preSum[i] = preSum[i-1] + arr[i];
        }
        return preSum;
    }

    static int rangeSum(int[] prefixSum,int i,int j){
        if(i == 0){
            return prefixSum[j];
        }
         
        int rangeSum = prefixSum[j] - prefixSum[i-1];
        return rangeSum;

    }

    public static void  main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array : ");
        int  n= sc.nextInt();
        
        if (n <= 0) {
            System.out.println("Invalid array size!");
            sc.close();
            return;
        }
        System.out.println("Enter the elements of Array :");
        int arr[]= new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the sumRange : ");
        int i = sc.nextInt();
        int j = sc.nextInt();

        if(i>=0 && i <= j && j<n){
            int prefixSum[] = prefixSum(arr);
            int rangeSum = rangeSum(prefixSum,i,j);

            System.out.println("Range Sum is : " + rangeSum);
        }else{
            System.out.println("enter a valid range !");
        }
        sc.close();

    }
}


/*

Time complexity

Build prefix array	    O(n)
One range query	        O(1)
q range queries     	O(q)
Extra space	            O(n)

*/