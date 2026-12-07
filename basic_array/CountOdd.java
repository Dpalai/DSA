package DSA.basic_array;

import java.util.Scanner;

public class CountOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array : ");
        int n= sc .nextInt();
        if(n>0){
            int count=0;
            System.out.println("Enter the numbers of Array");
            for(int i=0;i<n;i++){
                int x=sc.nextInt();
                if(x % 2!=0){
                    count++;
                }
            }
            System.out.println("There are " +count + " Odd number in the Array");
        }else{
            System.out.println("Enter the Array size grater than zero");
        }
        sc.close();
    }
}
