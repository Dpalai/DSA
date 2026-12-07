/*                       (Brute force Approach)
                        tc = O(min(m,n))

package DSA.basic_math;

import java.util.Scanner;

public class GcdOfTwoNumbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number : ");
        int m=sc.nextInt();
        System.out.println("Enter second number : ");
        int n=sc.nextInt();
        int gcd=1;

        if (m==0 && n==0){
            System.out.println("GCD is undefined");
            
        }else if(m<0 || n<0){
            System.out.println("enter 0 or positive numbers");
            
        }else if(m==0 || n==0){
            gcd=Math.max(m, n);
            System.out.println(" GCD of "+m+" & "+n+" is : "+ gcd);
           
        }else{
            int min=Math.min(m, n);
            for(int i=1;i<=min;i++){
                if(m%i==0 && n%i==0){
                 gcd=i;
                }
                
            }
            System.out.println(" GCD of "+m+" & "+n+" is : "+ gcd);
        }
        
        sc.close();
    }
}

*/

                 
            //        (Eueclidean Algorithm)
            //       GCD(A,B) = GCD(B,A mod B)
            // tc = O(log(min(m,n)))


package DSA.basic_math;

import java.util.Scanner;

public class GcdOfTwoNumbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number : ");
        int m=sc.nextInt();
        System.out.println("Enter second number : ");
        int n=sc.nextInt();
        int x=m;
        int y=n;
        int gcd=1;
        int temp;

        if (m==0 && n==0){
            System.out.println("GCD is undefined");
            
        }else if(m<0 || n<0){
            System.out.println("enter 0 or positive numbers");
            
        }else if(m==0 || n==0){
            gcd=Math.max(m, n);
            System.out.println(" GCD of "+m+" & "+n+" is : "+ gcd);
            
        }else{
            while(n != 0){
                temp=n;
                n=m%n;
                m=temp;
            }
            gcd=m;
            System.out.println(" GCD of "+x+" & "+y+" is : "+ gcd);
        }
        
        sc.close();
    }
}
