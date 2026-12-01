package DSA.pattern;

import java.util.Scanner;

public class Pattern_13 {
    public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=1;
        if(n>0){
        for(int i=1;i<=n;i++){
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
output example
Enter a number : 5

1 
2 3 
4 5 6 
7 8 9 10 
11 12 13 14 15

*/
