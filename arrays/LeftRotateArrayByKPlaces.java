package DSA.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class LeftRotateArrayByKPlaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array : ");
        int n= sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the Elements of Array : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the value of K(no. places to rotate) : ");
        int k = sc.nextInt();
        
        k = k%n;   //if k grater than input size ,ex=if n=5;k=7,then rotating 2 times(less loop) is same for 7 times !
        for(int j=1;j<=k;j++){
            int temp = arr[0];
            for(int i=0;i<n;i++){          
                if(i<n-1){
                    arr[i] = arr[i+1];
                }else{
                    arr[i] = temp;
                }
            }
        }
        
        //  OR 
        /*
        k = k%n;
        for(int j=1;j<=k;j++){
            for (int i = 1; i < n; i++) {
                arr[i - 1] = arr[i];
            }

            arr[n - 1] = temp; 
        }
        
        */
        System.out.println("The Rotated Array is : " +Arrays.toString(arr));
        sc.close();
    }
}
