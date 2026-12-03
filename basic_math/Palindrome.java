package DSA.basic_math;

import java.util.Scanner;

public class Palindrome {
        public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner sc= new Scanner(System.in);
        int num=sc.nextInt();
        int reverse=0;

       if(num>=0){  //here i go for positive number without any constarints it allows all int range positive numbers
            int x=num;
            while(x>0){
                        int digit=x%10;
                        x=x/10;
                        reverse=(reverse*10)+digit;
                    }
            if(num==reverse)
                System.out.println(num + " is a Pallindrome");
            else
                System.out.println(num + " is not a Pallindrome");
            
       }else{
        System.out.println("Enter a positive number :");
       }
       sc.close();
        
    }
}

/*
                            QUESTION
                            
                            You are given an integer n. You need to check whether the number is a palindrome number or not. Return true if it's a palindrome number, otherwise return false.

A palindrome number is a number which reads the same both left to right and right to left.

Example 1:
Input: n = 121

Output: true

Explanation: When read from left to right : 121.

When read from right to left : 121.

Example 2:
Input: n = 123

Output: false

Explanation: When read from left to right : 123.

When read from right to left : 321.

*/
