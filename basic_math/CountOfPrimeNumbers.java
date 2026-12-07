package DSA.basic_math;

import java.util.Scanner;

public class CountOfPrimeNumbers {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n=sc.nextInt();
        boolean isPrime=true;
        
        int count=0;
        if(n==1){
            System.out.println("0 Prime Numbers Till 1");
        }else if(n<=0){
            System.out.println("Enter a positive number ");
        }else{

            for(int j=2;j<=n;j++){
                
                for(int i=2;i*i<=j;i++){
                    if(j%i == 0){
                        isPrime=false;
                        break;
                    }
                }
                if(isPrime){
                    count++;
                }
                isPrime=true;
            }
            System.out.println(count + " numbers are Prime till " + n);
        }
        sc.close();
        
    }
}
