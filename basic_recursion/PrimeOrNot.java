package DSA.basic_recursion;

import java.util.Scanner;

public class PrimeOrNot {

    public static boolean isPrime(int n,int i){
        if (i > n / 2) {
            return true;
        }

        if (n % i == 0) {
            return false;
        }

    return isPrime(n, i + 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int n = sc.nextInt();
        
        if (n <= 1) {
            System.out.println(n + " is not a prime number.");
        } else {
            boolean result=isPrime(n, 2);
            if(result)
                System.out.println(n + " is a Prime number .");
            else
                System.out.println(n + " is not a Prime number .");
            sc.close();
        }        
    }
}
