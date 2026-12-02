package DSA.pattern;

import java.util.Scanner;

public class Pattern_22 {
public static void main(String args[]){
        System.out.println("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=(2*n)-1;

        if(n>0){
            for(int i=1;i<=x;i++){
                for(int j=1;j<=x;j++){
                       int min = Math.min(
                        Math.min(i, j),
                        Math.min(x-i+1, x-j+1));
                        System.out.print((n-min+1) + " ");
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
5 5 5 5 5 5 5 5 5 
5 4 4 4 4 4 4 4 5 
5 4 3 3 3 3 3 4 5 
5 4 3 2 2 2 3 4 5 
5 4 3 2 1 2 3 4 5 
5 4 3 2 2 2 3 4 5 
5 4 3 3 3 3 3 4 5 
5 4 4 4 4 4 4 4 5 
5 5 5 5 5 5 5 5 5 

*/
