package DSA.pattern;

import java.util.Scanner;


public class Pattern_17 {
    public static void main(String[] args) {
        System.out.println("Enetr a number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=(n-1);
        if(n>0){
            for(int i=1;i<=n;i++){
                char y='A';
                for(int j=1;j<=x;j++){
                    System.out.print(" ");
                }
                for(int k=1;k<=i;k++){
                    System.out.print(y);
                    y++;
                }

                char z=(char)('A'+i-2); // typecasting
                
                for(int l=i;l>=2;l--){
                    
                    System.out.print(z);
                    z--;
                }
                System.out.println();
                x--;
            }
        }else{
            System.out.println("Enter a number grater than zero");
        }
        sc.close();
    }
}

/*
example
Enetr a number : 5
    A
   ABA
  ABCBA
 ABCDCBA
ABCDEDCBA

*/