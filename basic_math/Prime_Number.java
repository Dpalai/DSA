package DSA.basic_math;

import java.util.Scanner;

public class Prime_Number {
    public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        boolean isPrime=true;
        
        if(n<2){
            System.out.println("Eter a number grater than one");
            System.exit(1);
        }
        for(int i=2;i*i<=n;i++){
            if(n%i == 0){
                isPrime=false;
                break;
            }
        }
        if(isPrime)
            System.out.println(n + " is a Prime Number");
        else
            System.out.println(n + " is not a prime number");
        sc.close();
    }
}


/*

            OR


public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int count=0;
        if(n<2){
            System.out.println("Eter a number grater than one");
            System.exit(1);
        }
        for(int i=1;i*i<=n;i++){
            if(n%i == 0){
                count++;
            }
        }
        if(count == 1)
            System.out.println(n + " is a Prime Number");
        else
            System.out.println(n + " is not a prime number");
        sc.close();
    }
        
    */