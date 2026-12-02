package DSA.pattern;
import java.util.Scanner;
public class Pattern_21 {
    public static void main(String args[]){
        System.out.println("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        if(n>0){
            for(int i=1;i<=n;i++){
                for(int j=1;j<=n;j++){
                    if(i==1||i==n||j==1||j==n){
                        System.out.print("*");
                    }else{
                        System.out.print(" ");
                    }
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
*****
*   *
*   *
*   *
*****

*/
