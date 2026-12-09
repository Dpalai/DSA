package DSA.basic_recursion;

import java.util.Scanner;

public class Factorial {

    public static long fact(int n){
        if(n == 0){      // long bcz int range can exceed vry fast for the factorial
            return 1;
        }
        return n*fact(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        if(n>=0){
            long result = fact(n);
            System.out.println("Factorial of "+n+" is : "+result);
        }else{
            System.out.println("Enter a Positive Number : ");
        }
        sc.close();
    }
}
