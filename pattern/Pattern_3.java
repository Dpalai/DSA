package DSA.pattern;

import java.util.Scanner;

public class Pattern_3 {
    public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n>0){
            for(int i=1;i<=n;i++){
                for(int j=1;j<=i;j++){
                    System.out.print(j);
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
output ex: for n=7
1
12
123
1234
12345
123456
1234567

*/
