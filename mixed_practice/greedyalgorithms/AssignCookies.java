package DSA.mixed_practice.greedyalgorithms;

import java.util.Arrays;
import java.util.Scanner;
// LEET CODE - 455. Assign Cookies
public class AssignCookies {

    static int findChildrenNumber(int[] greed, int[] cookies){
        Arrays.sort(greed);
        Arrays.sort(cookies);

        int i=0;
        int j=0;
        int count=0;

        while( i < greed.length && j < cookies.length){
            if(cookies[j] >= greed[i]){
                i++;
                j++;
                count++;
            }else{
                j++;
            }
        }
        return count;
    }
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);

       System.out.println("Enter the size of greed Array : ");
       int n =sc.nextInt();

       System.out.println("Enter th elemnts of greed Array : ");
       int greed[] = new int[n];
       for(int i =0;i<n;i++){
        greed[i] = sc.nextInt();
       }
       
       System.out.println("Enter the size of cookies Array : ");
       int m =sc.nextInt();

       System.out.println("Enter th elemnts of cookies Array : ");
       int cookies[] = new int[m];

       for(int i =0;i<m;i++){
        cookies[i] = sc.nextInt();
       }
       
       int result = findChildrenNumber(greed,cookies);
       System.out.println("The number of children can get cookies is : " + result);
       sc.close();

    }
}


// time complexity = O (nlogn + mlogm)
// space complexity = Auxiliary space	O(log n + log m) for Java sorting