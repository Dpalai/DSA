package DSA.pattern;

import java.util.Scanner;

public class Pattern_6 {
     public static void main(String[] args) {
        System.out.println("Enter a Number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n>0){
            for(int i=1;i<=n;i++){
                for(int j=1;j<=(n+1)-i;j++){
                    System.out.print(j);
                }
                System.out.println();
            }
        }else{
            System.out.println("Enter a Number grater than zero");
        }
        sc.close();
    }
}

/* 
output ex: for n=5

12345
1234
123
12
1

*/

