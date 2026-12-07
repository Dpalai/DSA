package DSA.basic_array;

import java.util.Arrays;
import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of Array : ");
        int n= sc.nextInt();
        if(n>0){
            int arr[]=new int[n];
            
            System.out.println("Enter the elements of Array : ");
            
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            //using two pointer     tc=O(n),Axualary space = O(1)       

            for(int i=0;i<n/2;i++){
                int j= (n-1-i);
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
            System.out.println(Arrays.toString(arr));
        }else{
            System.out.println("Enter the Array size grater than zero ");
        }
        sc.close();
    }
}


/*    here TC and Sc =O(n)

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of Array : ");
        int n= sc.nextInt();
        if(n>0){
            int x=n;
            int arr[]=new int[n];
            int rev[]=new int[n];
            System.out.println("Enter the elements of Array : ");
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            for(int i=0;i<n;i++){
                rev[i]=arr[x-1];
                x--;
            }
            System.out.println(Arrays.toString(rev));
        }else{
            System.out.println("enter the Array size grater than zero ");
        }
        sc.close();
    }
        
    */