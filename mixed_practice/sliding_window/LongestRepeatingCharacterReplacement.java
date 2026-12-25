package DSA.mixed_practice.sliding_window;

import java.util.Scanner;    //Leet Code - 424

public class LongestRepeatingCharacterReplacement {

    static int charReplacement(String s,int k){
        int left = 0;
        int maxFreq = 0;    
        int maxLength =0;

        int freq[] = new int[26];

        for(int right=0;right<s.length();right++){
            char ch= s.charAt(right);
            freq[ch-'A']++;
            maxFreq = Math.max(maxFreq,freq[ch-'A']);
            while((right - left +1) - maxFreq > k){
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
    // Time: \(O(n)\)
   // Auxiliary space: \(O(26)=O(1)\)
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The String All Capital letter : ");
        String s = sc.next();
        System.out.println("Enter the value u wants to replace the letter : ");
        int k = sc.nextInt();
        int result = charReplacement(s,k);
        System.out.println(result);
        sc.close();
    }
}
