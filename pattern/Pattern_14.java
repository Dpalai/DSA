package DSA.pattern;

import java.util.Scanner;

public class Pattern_14 {
    public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        if(n>0){
            for(int i=1;i<=n;i++){
                char x='A';
                for(int j=1;j<=i;j++){
                System.out.print(x + " ");
                 x++;   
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
Example
Enter a number : 8

A 
A B 
A B C 
A B C D 
A B C D E 
A B C D E F 
A B C D E F G 
A B C D E F G H 

*/
