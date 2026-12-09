package DSA.basic_recursion;

import java.util.Scanner;

public class StringPalindrome {

    public static boolean isPlaindrome(char[] arr,int i,int n){
        if(i>=n-1){
            return true;
        }
        if(arr[i] == arr[n-1]){
            return isPlaindrome(arr, i+1, n-1);
        }
        return false;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name : ");
        String s=sc.next();
        char arr[] = s.toCharArray();
        int i=0;
        int n=s.length();
        boolean result = isPlaindrome(arr, i, n);
        if(result)
            System.out.println(s + " is a Palindrome .");
        else
            System.out.println(s + " is not a Palindrome .");
        sc.close();
    }
}
