package DSA.basic_recursion;

import java.util.Scanner;

public class SumOfFirstNNumbers {

    public static int sum(int n){
        if(n == 0){
            return 0;
        }
        return n + sum(n-1);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        int result = 0;
        if(n>=0){
            result = sum(n);
            System.out.println("Sum of First "+n + " Number is : " +result);
        }else{
            System.out.println("Enter a positive number !");
        }
        sc.close();
        
    }
}
