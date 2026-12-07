package DSA.basic_array;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter size of array : ");
        int n=sc.nextInt();
        if(n>0){
            int arr[]= new int[n];
            int sum =0;
            System.out.println("Eter numbers of array : ");
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            // System.out.println(Arrays.toString(arr));
            for(int i=0;i<n;i++){
                sum += arr[i];
            }
            System.out.println("Sum of Element of Array is : "+ sum);
        }else{
            System.out.println("enter Arrays size grater than zero !");
        }
        sc.close();
    }
}


/*

we can reduce the space complexity by not storing the aarys bcz our 
goal is the sum not the array to print so

int sum=0;
for(int i=0;i<n;i++){
   int x=sc.nextInt();
   sum += x;
}


This reduces auxiliary storage from O(n) to O(1).

*/