package DSA.pattern;

import java.util.Scanner;

public class Pattern_4 {
    public static void main(String[] args) {
        System.out.println("Emnetr a Number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n>0){
            for(int i=1;i<=n;i++){
                for(int j=1;j<=i;j++){
                    System.out.print(i);
                }
                System.out.println();
            }
        }else{
            System.out.println("enter a number grater than zero");
        }
        sc.close();
    }
}

/* 
output ex: for n=5
1
22
333
4444
55555

*/
