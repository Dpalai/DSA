package DSA.arrays;

import java.util.Scanner;
            // this is not a Optimal Approach 
public class CountUnique {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array : ");
        int n= sc.nextInt();
        if(n>0){
            int arr[] = new int[n];
            System.out.println("Enter the Elements of Array : ");
            for(int i=0;i<n;i++){
                arr[i] = sc.nextInt();
            }
            int count=1;
            
            for(int i=1;i<n;i++){
                int x=1;
                boolean k=true;
                for(int j=i;j>0;j--){
                    
                    if(arr[i] == arr[i-x]){
                        k=false;
                        break;   
                    }
                    x++;
                }
                if(k){
                    count++;
                }
            }
            System.out.println(count+" Unique Numbers in the Array ");
            sc.close();
        }else{
            System.out.println("Enter a valid size of Array !");
        }
    }
}          // [ Tc =O(n^2) , sc = O(1) ]



/*
               Optimal Approach Using - HashSet
        [ tc = O(n) , sc = O(n) ]



    HashSet<Integer> hs = new HashSet<>();

    for(int i=0;i<n;i++){
      hs.add(arr[i]);
 
    }
      
    System.out.println( hs.size() + " unique elemnts are in the Array");
*/