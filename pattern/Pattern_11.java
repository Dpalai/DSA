package DSA.pattern;

import java.util.Scanner;

public class Pattern_11 {
    public static void main(String args[]){
        System.out.println("Enetr the number : ");
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();

        if(n>0){
            for(int i=1;i<=n;i++){
                for(int j=1;j<=i;j++){
                    if(i%2==1 && j%2==1){
                        System.out.print("1");
                 }else if(i%2==0 && j%2==1){
                        System.out.print("0");
                 }else if(i%2==0 && j%2==0){
                        System.out.print("1");
                 }else{
                        System.out.print("0");
                    }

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
output exampl: n=5

1
01
101
0101
10101

*/