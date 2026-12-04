package DSA.basic_math;
import java .util.Scanner;

public class Armstrong_Number {
    public static void main(String args[]){
        System.out.println("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        int x=1;
        int z=0;
        int m=n;
        if(n<0){
            System.out.println("Enter a positive number !");
            System.exit(1);
        }
        if(n==0){
            count=1;
        }else{
            while(n>0){
                n=n/10;
                count++;
            }
        }
       // System.out.println(count);   //counts the number of digit
        n=m;
        while(m>0){
            for(int j=1;j<=count;j++){   // instade of for loop we can also use 
                int y = m%10;             // Math.pow(base,exponent)  method
                x = x*y;            // int y = m%10;
            }                      // x = (int)Math.pow(y,count);   // typecasted to int
            z=z+x;
            m=m/10;
            x=1;
        }
        if(n==z){
            System.out.println(n + " is a Armstrong Number ");
        }else{
            System.out.println(n + " is not a Armstrong Number ");
        }
        sc.close();
    }
}


/*
                 QUESTION

You are given an integer n. You need to check whether it is an armstrong number or not. Return true if it is an armstrong number, otherwise return false.

An armstrong number is a number which is equal to the sum of the digits of the number, raised to the power of the number of digits.

Example 1:
Input: n = 153

Output: true

Explanation: Number of digits : 3.

13 + 53 + 33 = 1 + 125 + 27 = 153.

Therefore, it is an Armstrong number.

Example 2:
Input: n = 12

Output: false

Explanation: Number of digits : 2.

12 + 22 = 1 + 4 = 5.

Therefore, it is not an Armstrong number.

*/
