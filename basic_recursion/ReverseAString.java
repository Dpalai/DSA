package DSA.basic_recursion;

import java.util.Scanner;

public class ReverseAString {

      public static String rev(char[] arr,int i,int n){
         if (i >= n) {
            return new String(arr);
         }

         char temp = arr[i];
         arr[i] = arr[n-1];
         arr[n-1] = temp;

         return rev(arr, i+1, n-1);
      }
     public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String : ");
        String s= sc.next();
        char arr[]=s.toCharArray();
        int i=0;
        int n=s.length();
        String result = rev(arr,i,n);
        System.out.println(result);
        sc.close();


     }
}
