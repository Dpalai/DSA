package DSA.basic_math;

import java.util.Scanner;

public class LcmOfTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number : ");
        int m=sc.nextInt();
        System.out.println("Enter second number : ");
        int n=sc.nextInt();
        
   
        if(m>0 && n>0){        // LCM(A,B) = (A*B)/GCD(A,B);
            int lcm = (m*n) /gcd(m, n);
            System.out.println("LCM of "+ m+ " & "+n+" is : "+lcm);
        }else
            System.out.println("Enter numbers grater than 0");

        sc.close();

    }

    public static int gcd(int m,int n){
        int temp=0;
        int gcd;
         while(n != 0){
                temp=n;
                n=m%n;
                m=temp;
            }
            gcd=m;
        return gcd;
    }

    
}  // Time complexity: O(log(min(m,n)))
