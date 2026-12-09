package DSA.basic_recursion;

import java.util.Scanner;

public class SumOfArrayElement {

    public static int sumArray(int[] arr,int n){
        if(n==0){
            return 0 ;
        }
        return arr[n-1] + sumArray(arr,n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of Array : ");
        int n= sc .nextInt();
        if(n>0){
            System.out.println("Enter elements of Array : ");
            int[] arr=new int[n];

            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            int result = sumArray(arr,n);
            System.out.println("Sum of array elements: " + result);
        }else{
            System.out.println("Enter a Valid Size Of Array : ");
        }

        sc.close();
    }
}
