package DSA.pattern;

import java.util.Scanner;

public class Pattern_18 {
    public static void main(String[] args) {
        System.out.println("Enter a Number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        char x=(char)('A'+(n-1));
        char m=0;
        if(n>0){
            for(int i=1;i<=n;i++){
                
                for(int j=1;j<=i;j++){
                    if(m==0)
                    System.out.print(x);    //e    <- for n=5
                    System.out.print(m);    //d e,...
                    m++;     //e ..
                }
                m=(char)(x-i);    //d c b a
            
                System.out.println();
            }
        }else{
            System.out.println("Enter a NUmber Grater than zero");
        }
        sc.close();
    }
}

/*
Enter a Number : 
5
E
DE
CDE
BCDE
ABCDE

 */
