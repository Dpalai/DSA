package DSA.mixed_practice.sliding_window;

import java.util.Arrays;
import java.util.Scanner;
//leet code - 567
public class PermutationInString {
    static boolean isPermutationPresent(String s1,String s2){
        int freq1[] = new int[26]; // if we work with only Uppercase or nly Lowercase we will take 26
        int freq2[] = new int[26];

        if(s1.length() > s2.length()){
            return false ;
        }

        
        for(int i=0;i<s1.length();i++){
            char ch = s1.charAt(i);
            freq1[ch - 'a']++;
        }
        int window = s1.length();
        for(int i=0;i<window;i++){
            char ch = s2.charAt(i);
            freq2[ch - 'a']++;
        }

        int left = 0;
        if(Arrays.equals(freq1, freq2)){
            return true;
        }else{

            for(int right=window;right<s2.length();right++){

                char in = s2.charAt(right);
                freq2[in - 'a']++;

                char out = s2.charAt(left);
                freq2[out - 'a']--;
                left++;

                if(Arrays.equals(freq1, freq2)){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        // all input are small case
        System.out.println("Enter the 1st String : ");
        String s1 = sc.next();
        System.out.println("Enter the 2nd String : ");
        String s2 = sc.next();
        boolean result = isPermutationPresent(s1,s2);
        System.out.println(result);
        sc.close();
    }
}

/*
Complexity	

Time	           O(26 × n) = O(n)
Auxiliary space	   O(26) = O(1) 

*/