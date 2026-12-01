package DSA.pattern;

import java.util.Scanner;

public class Pattern_2{
    public static void main(String args[]){
        System.out.println("Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n>0){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
           }
        }else{
            System.out.println("enter a Number grater than zero to get a pettern");
        }
        sc.close();
    }
}
/* 
output ex: for n=5
*
**
***
****
*****
*/