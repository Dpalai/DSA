package DSA.pattern;

import java.util.Scanner;

public class Pattern_5 {
    public static void main(String[] args) {
        System.out.println("Enter a Number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n>0){
            for(int i=1;i<=n;i++){
                for(int j=n;j>=i;j--){
                    System.out.print("*");
                }
                System.out.println();
            }
        }else{
            System.out.println("Enter a Number grater than zero");
        }
        sc.close();
    }
}

/*   we can do this also

        for(int i=1;i<=n;i++){
            for(int j=1;j<=(n+1)-i;j++){
               System.out.print("*");
            }
          System.out.println();
        }
 */

        /* 
output ex: for n=5

*****
****
***
**
*
*/
