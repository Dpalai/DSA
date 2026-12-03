package DSA.basic_math;

import java.util.Scanner;

public class CountAllDigitsOfANumber {
    public static void main(String args[]){
        System.out.println("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        if(n==0){
            System.out.println("1");
            
        }else if(n>0 && n<=5000){
            for(int i=1;n>0;i++){
                n=n/10; // n/=10;
                count++;
            }
             System.out.println(count); 
        }else{
            System.out.println("Enter a number between 0 and 5000 (inclusive):");
        }
        sc.close();
    }
}

/*
                             OR
if(n==0){
count=1;
}else{
   while(n>0){
   n=n/10;
   count++;
   }
}
System.out.println(count);
                             */



/*                  QUESTION


You are given an integer n. You need to return the number of digits in the number.

The number will have no leading zeroes, except when the number is 0 itself.

Example 1:
Input: n = 4

Output: 1

Explanation: There is only 1 digit in 4.

Example 2:
Input: n = 14

Output: 2

Explanation: There are 2 digits in 14.

Example 3:
Input: n = 0

Output: 1

Explanation: 0 has 1 digit (exception condition in question).

Example 4:
Input: n = 004

Output: 1

Explanation: There is only 1 digit in 004,leading 0s' won't count.

*/