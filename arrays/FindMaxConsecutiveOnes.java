package DSA.arrays;

import java.util.Scanner;

public class FindMaxConsecutiveOnes {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements of the Array(Only 0 and 1 are allowed) : ");
        boolean valid =true;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i] != 1 && arr[i] !=0){
                valid = false;
                break;
            }
        }
        if (!valid) {
            System.out.println("Not a valid input for a Binary Array.");
            sc.close();
            return;
        }

        int count = 0;
        int max = 0;
        for(int i=0;i<n;i++){
            if(arr[i] == 1){
                count++;
                if(count > max){
                    max =count;  
                }
            }else{
            
            count =0;
            }
        }
        System.out.println(max + " max Consucatives 1s in th Binary Array .");
    }
}
