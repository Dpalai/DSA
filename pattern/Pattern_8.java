package DSA.pattern;

import java.util.Scanner;

public class Pattern_8 {
    public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=n;
        if(n>0){
        for(int i=n;i>=1;i--){
            for(int j=n;j>x;j--){
                System.out.print(" ");
            }
            for(int k=(2*i)-1;k>=1;k--){
                System.out.print("*");
            }
            System.out.println();
            x--;
        }
    }else{
        System.out.println("enter a number grater than zero");
    }
        sc.close();
    }
}

/* 
output ex: for n=5

*********
 *******
  *****
   ***
    *

*/

