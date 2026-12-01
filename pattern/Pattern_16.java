package DSA.pattern;

import java.util.Scanner;

public class Pattern_16 {
        public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        char x='A';
        if(n>0){
            for(int i=1;i<=n;i++){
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
Enter a number : 6

A 
B B 
C C C 
D D D D 
E E E E E 
F F F F F F 

*/
