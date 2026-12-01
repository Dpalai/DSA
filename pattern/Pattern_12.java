package DSA.pattern;

import java.util.Scanner;

public class Pattern_12 {
    public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=(n-1);
        if(n>0){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            for(int k=1;k<=2*x;k++){
                System.out.print(" ");
            }
            for(int l=i;l>=1;l--){
                System.out.print(l);
            }
            x--;
            System.out.println();
        }
    }else{
        System.out.println("Enter a number grater than zero");
    }
        sc.close();
    }
}

/*
output example:
Enter a number : 5

1        1
12      21
123    321
1234  4321
1234554321

*/
