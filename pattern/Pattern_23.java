package DSA.pattern;

import java.util.Scanner;

public class Pattern_23 {
        public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        char x='A';
        if(n>0){
            for(int i=n;i>=1;i--){
                for(int j=1;j<=i;j++){
                System.out.print(x + " ");   
                }
                x++;
                System.out.println();
            }
        }else{
            System.out.println("Enter a number grater than zero");
        }
        sc.close();
    }
}

/*
example
Enter a number :5

A A A A A 
B B B B 
C C C 
D D 
E 

*/
