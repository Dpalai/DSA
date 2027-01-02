package DSA.mixed_practice.recursion_backtracking;

import java.util.Scanner;

public class Fibonacci {

    public static long fibonacci(int n){
        if(n == 0){      // long is used because Fibonacci values can exceed int range.
            return 0;
        }
        if(n == 1){
            return 1;
        }
        return fibonacci(n-1) + fibonacci(n-2);
    }

    /*
    
        Time Complexity: O(2ⁿ) — exponential, because each call creates two recursive calls in most cases.
        Auxiliary Space: O(n) — maximum recursive call-stack depth.

        we will optimize it in the DYNAMIC PROGRAMMING Section 
*/
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the non negative number : ");
        int n = sc.nextInt();
        if(n>=0){
            long result = fibonacci(n);
            System.out.println("Fibonacci of "+n+" is : "+result);
        }else{
            System.out.println("Enter a Positive Number : ");
        }
        sc.close();
    } 
}
