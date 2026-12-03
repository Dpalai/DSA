package DSA.basic_math;

import java.util.Scanner;

public class OddDigitsInANumber {
    public static void main(String[] args) {
        System.out.println("Enter a Number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        if(n>=0 && n<=5000){
            if(n==0){
                count=1;
            }else{
                while(n>0){
                int x=n%10;
                n=n/10;
                if(x%2!=0){
                    count++;
                    }
                }
                System.out.println(count);
            }
        }else{
            System.out.println("Enter a number between 0 and 5000 (inclusive):" );
        }
        sc.close();
    }
}

/*

You are given an integer n. You need to return the number of odd digits present in the number.

The number will have no leading zeroes, except when the number is 0 itself.

Example 1:
Input: n = 5

Output: 1

Explanation: 5 is an odd digit.

Example 2:
Input: n = 25

Output: 1

Explanation: The only odd digit in 25 is 5.

Constraints:
0 <= n <= 5000
n will contain no leading zeroes except when it is 0 itself.


*/
