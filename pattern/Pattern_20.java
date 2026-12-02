package DSA.pattern;

import java.util.Scanner;

public class Pattern_20 {
    public static void main(String args[]){
        System.out.println("Enter a number : ");
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        if(n>0){
            for(int i=1;i<=n;i++){
                for(int j=1;j<=i;j++){
                    System.out.print("*");
                }
                for(int k=1;k<=2*(n-i);k++){
                    System.out.print(" ");
                }
                for(int l=1;l<=i;l++){
                    System.out.print("*");
                }
                System.out.println();
            }
            for(int i=1;i<=n;i++){
                for(int j=n;j>=i;j--){
                    System.out.print("*");
                }
                for(int k=1;k<=2*(i-1);k++){
                    System.out.print(" ");
                }
                for(int l=1;l<=(n+1)-i;l++){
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

Enter a number : 
5
*        *
**      **
***    ***
****  ****
**********
**********
****  ****
***    ***
**      **
*        *

*/
