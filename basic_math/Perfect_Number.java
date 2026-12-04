package DSA.basic_math;

import java.util.Scanner;

public class Perfect_Number {
    public static void main(String args[]){
        System.out.println("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        if(n>0){
            int x = 0;
            for(int i=1;i*i<=n;i++){  //
                if(n%i==0){          //   time complexity = (O(√n)
                    x=x+i;

                    if(i != n/i && n/i != n){
                        x = x+(n/i);
                    }
                }
            }
            if(n==x)
                System.out.println(n + " is a Perfect Number");
            else
                System.out.println(n + " is not a Perfect Number");
            
        }else{
            System.out.println("enter a positive number");
        }
        sc.close();
    }
}

/*Approach: 2


 for(int i=1;i<n;i++){            //loop runs or (n-1) times
                if(n%i==0){        
                    x=x+i;        // time complexity = O(n)
                }
            }


  Approach :3


 for(int i=1;i<=n/2;i++){  //instade of i < n we can use i <= n/2 ,so the loop run half of it,
                if(n%i==0){          //Because no proper divisor of a positive integer can be greater than half of that integer
                    x=x+i;
                }            // time complexity =O(n/2) ~ O(n)
            }
                
            QUESTION


            You are given an integer n. You need to check if the number is a perfect number or not. Return true if it is a perfect number, otherwise, return false.

A perfect number is a number whose proper divisors (excluding the number itself) add up to the number itself.

Example 1:
Input: n = 6

Output: true

Explanation: Proper divisors of 6 are 1, 2, 3.

1 + 2 + 3 = 6.

Example 2:
Input: n = 4

Output: false

Explanation: Proper divisors of 4 are 1, 2.

1 + 2 = 3.
            
            
            
            */
