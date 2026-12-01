package DSA.pattern;

import java.util.Scanner;

public class Pattern_10 {
    public static void main(String args[]){
        System.out.println("Enetr a number : ");
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        if(n>0){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n-1;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }else{
        System.out.println("Enter a number grater than zero");
    }
        sc.close();
    }
}

/*
output example:n=6
*
**
***
****
*****
******
*****
****
***
**
*

*/
