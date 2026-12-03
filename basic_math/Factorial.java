package DSA.basic_math;
import java.util.Scanner;

public class Factorial {
    public static void main(String args[]){
        System.out.println("Enter a number : ");
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int y=n;
        int x=1;
        if(n>=0){
            /*

            while(n>1){
                 x = x*n;
                 n--;
            }
             System.out.println("Factorial of "+y+" is : " +x);

             */
                                //   OR

            /*

            for(int i=0;i<n;i++){
                x=x*(n-i);
            }
            System.out.println("Factorial of "+y+" is : " +x);

            */
                      //  OR
            for(int i=1;i<=n;i++){
                x=x*i;
            }
            System.out.println("Factorial of "+y+" is : " +x);
                    
        }else{
            System.out.println("Enter a positive number");
        }
        sc.close();
    }
}


/*                           QUESTION

You are given an integer n. Return the value of n! or n factorial.

Factorial of a number is the product of all positive integers less than or equal to that number.

Example 1:
Input: n = 2

Output: 2

Explanation: 2! = 1 * 2 = 2.

Example 2:
Input: n = 0

Output: 1

Explanation: 0! is defined as 1

*/
