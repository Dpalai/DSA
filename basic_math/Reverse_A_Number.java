package DSA.basic_math;

import java.util.Scanner;

public class Reverse_A_Number {
    public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner sc= new Scanner(System.in);
        int num=sc.nextInt();
        int reverse=0;

       if(num>=0 && num<=5000){  //constraints --> (0<=n<=5000)
                while(num>0){
                    int digit=num%10;
                    num=num/10;
                    reverse=(reverse*10)+digit;
                }
                System.out.println(reverse);
       }else{
        System.out.println("Enter a number 0<=num<=5000(inclusive):");
       }
       sc.close();
        
    }
}


/*
                                  OR
                    (using method for code reusable)

package DSA.basic_math;

import java.util.Scanner;

public class Reverse_A_Number {

    public int reverse(int num){
            int rev=0;
            while(num>0){
                int digit=num%10;
                rev = (rev*10)+digit;
                num = num/10;
            }
           
        return rev;
       }
    public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner sc= new Scanner(System.in);
        int num=sc.nextInt();
        int rev=0;
       if(num>=0 && num<=5000){
            Reverse_A_Number obj=new Reverse_A_Number();
            int result=obj.reverse(num);
            System.out.println(result);
       }else{
        System.out.println("Enter a number 0<=num<=5000(inclusive):");
       }

        sc.close();
    }
}

*/


/*

                          OR 
                (using STATIC method)

package DSA.basic_math;

import java.util.Scanner;

public class Reverse_A_Number {

    public static int reverse(int num){
            int rev=0;
            while(num>0){
                int digit=num%10;
                rev = (rev*10)+digit;
                num = num/10;
            }
           
        return rev;
       }
    public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner sc= new Scanner(System.in);
        int num=sc.nextInt();

       if(num>=0 && num<=5000){  //constraints --> (0<=n<=5000)
            int result = reverse(num);
            System.out.println(result);
       }else{
        System.out.println("Enter a number 0<=num<=5000(inclusive):");
       }
       sc.close();
        
    }
}
                          */

/*
                            question
                            
 You are given an integer n. Return the integer 
 formed by placing the digits of n in reverse order.

Example 1:
Input: n = 25

Output: 52

Explanation: Reverse of 25 is 52.

Example 2:
Input: n = 123

Output: 321

Explanation: Reverse of 123 is 321.

*/
