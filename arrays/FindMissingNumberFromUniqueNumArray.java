package DSA.arrays;

import java.util.Arrays;
import java.util.Scanner;

//this approach takes Tc = O(nlogn) sc = depends on sort
public class FindMissingNumberFromUniqueNumArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the range of Array from zero to : ?");
        int n=sc.nextInt();
        if(n>0){
            int arr[] = new int[n];
            System.out.println("Enter the Unique* numbers of Array except the missing number");
            for(int i=0;i<n;i++){
                arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);
            boolean k = true;
            for(int i=0;i<n;i++){
                if(arr[i] != i){
                    System.out.println("The Missing number is : "+i);
                    k=false;
                    break;
                }
            }
            if(k)
            System.out.println("The missing number is : "+n);
        }else{
            System.out.println("Enter valid Array Size !");
        }
        sc.close();
    }
}

/*
Optimal Approach - Sum formula TC = O(n) , sc: O(1)

int expectSum = (n*(n+1))/2;
int actualSum = 0;
for(int i=0;i<n;i++){
    actualSum += arr[i];
}
int missingNum = expectSum - actualSum;

System.out.println("Missing number: " + missingNum);

*/



/*
 Another optimal approach: XOR  Time: O(n) , sc: O(1)

int xor = n;

for (int i = 0; i < n; i++) {
    xor = xor ^ i ^ arr[i];
}

System.out.println("Missing number: " + xor);

*/