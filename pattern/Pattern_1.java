package DSA.pattern;

import java.util.Scanner;

public class Pattern_1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number :");
        int n=sc.nextInt();

        if(n>0){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        }else{
            System.out.println("Please Enter number grater than zero to get the resulted Pattern");
        }
        sc.close();
    }
}


/* 
output ex: for n=5

*****
*****
*****
*****
*****

*/