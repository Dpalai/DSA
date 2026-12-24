package DSA.mixed_practice.sliding_window;

import java.util.HashSet;
import java.util.Scanner;

public class LongestSubstringWithoutRepeatingCharacter {

    static int subStringLen(char[] arr){
        int i=0;
        int maxLength = 0;

        HashSet<Character> hs = new HashSet<>();
        for(int j=0;j<arr.length;j++){
            while(hs.contains(arr[j])){
                hs.remove(arr[i]);
                i++;
            }
            hs.add(arr[j]);
            maxLength = Math.max(maxLength,j-i+1);
        }
        return maxLength;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String : ");
        String s = sc.next();
        if(s.length() > 0){
            char arr[]=new char[s.length()];
            for(int i=0;i<s.length();i++){
                arr[i] = s.charAt(i);
            }
            int result = subStringLen(arr);
            System.out.println("length of Longest Substring without repeating character is : "+result);
        }else{
            System.out.println("Enter a valid String !");
        }
        sc.close();
    }
}


/*  LEET CODE -3

in this approach we dont need a extra char[]


class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i=0;
        int max=0;
        HashSet<Character> hs = new HashSet<>();
        for(int j=0;j<s.length();j++){
            while(hs.contains(s.charAt(j))){
                hs.remove(s.charAt(i));
                i++;
            }
            hs.add(s.charAt(j));
            max = Math.max(max,j-i+1);
        }
        return max;
    }
}
    
*/