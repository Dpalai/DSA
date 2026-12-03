package DSA.basic_math;
import java.util.Scanner;

public class LargestDigitInNumber {
    public static void main(String[] args) {
        System.out.println("Enter a Number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int large=0;
        if(n>=0){
            while(n>0){
                int x=n%10;
                if(x>large){
                    large=x;
                }
                n=n/10;
            }
            System.out.println(large + " is the Largest digit");
        }else{
            System.out.println("enter a positive number");
        }
    }
}

/*
                        Question

You are given an integer n. Return the largest digit present in the number.

Example 1:
Input: n = 25

Output: 5

Explanation: The largest digit in 25 is 5.

Example 2:
Input: n = 99

Output: 9

Explanation: The largest digit in 99 is 9.

*/