package DSA.basic_string;

import java.util.HashMap;
import java.util.Scanner;

public class AnagramString {

    public static boolean isAnagram(String in,String ck){
        if(in.length() != ck.length()){
            return  false;
        }

        HashMap<Character,Integer> mapin = new HashMap<>();
        for(int i=0;i<in.length();i++){
             mapin.put(in.charAt(i), mapin.getOrDefault(in.charAt(i), 0) +1);
        }

         HashMap<Character,Integer> mapck = new HashMap<>();
         for(int i=0;i<ck.length();i++){
              mapck.put(ck.charAt(i), mapck.getOrDefault(ck.charAt(i), 0) +1);
         }

        return mapin.equals(mapck) ;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String : ");
        String in = sc.next();
        System.out.println("Enter the String to check Anagram or not : ");
        String ck = sc.next();

        boolean result = isAnagram(in,ck);
        if(result)
            System.out.println("is Anagram");
        else
            System.out.println("not Anagram");
        sc.close();
    }
}


/*
                       USING SINGLE HASHMAP
                       ====================
   
   public static boolean isAnagram(String in, String ck) {

    if (in.length() != ck.length()) {
        return false;
    }

    HashMap<Character, Integer> mapin = new HashMap<>();

    for (int i = 0; i < in.length(); i++) {
        mapin.put(in.charAt(i),
            mapin.getOrDefault(in.charAt(i), 0) + 1);
    }

    for (int i = 0; i < ck.length(); i++) {

        char ch = ck.charAt(i);

        if (!mapin.containsKey(ch) || mapin.get(ch) == 0) {
            return false;
        }

        mapin.put(ch, mapin.get(ch) - 1);
    }

    return true;
}*/

/*              QUESTION


52. Valid Anagram
Given two strings s and t, return true if t is an anagram of s, and false otherwise.

An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase, typically using all the original letters exactly once.

Example 1:
Input : s = "anagram" , t = "nagaram"

Output : true

Explanation :

We can rearrange the characters of string s to get string t as frequency of all characters from both strings is same.

Example 2:
Input : s = "dog" , t = "cat"

Output : false

Explanation :

We cannot rearrange the characters of string s to get string t as frequency of all characters from both strings is not same.*/