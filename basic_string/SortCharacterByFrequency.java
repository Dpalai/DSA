package DSA.basic_string;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class SortCharacterByFrequency {

    public static char[] sortByFreq(String s){

        HashMap<Character,Integer> map = new HashMap<>();
        // Count frequency
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0) +1);
        }
        // Store unique characters
        ArrayList<Character> alist = new ArrayList<>(map.keySet());

        // Sort by frequency, then alphabetically
        alist.sort((a,b) -> {
                        if(! map.get(a).equals(map.get(b))){
                           return map.get(b) - map.get(a);
                        }
                        return a-b;
                    });
        
        // Convert ArrayList to char[]
        char[] result = new char[s.length()];

        for(int i=0;i<alist.size();i++){ //here itook i<s.length() earlier ,which gives a outofbound acces exception
            result[i] = alist.get(i);    //bcz if uniques ch is less the then length of string then it will access out of bound so;
        }

        return result;

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter The String : ");
        String s = sc.next();
        char[] result = sortByFreq(s);

        System.out.println("Sorted by frequency:");
        System.out.println(result);

        sc.close();
    }
}

/*

You are given a string s. Return the array of unique characters, sorted by highest to lowest occurring characters.

If two or more characters have same frequency then arrange them in alphabetic order.

Example 1:
Input : s = "tree"

Output : ['e', 'r', 't' ]

Explanation :

The occurrences of each character are as shown below :

e --> 2

r --> 1

t --> 1.

The r and t have same occurrences , so we arrange them by alphabetic order.

Example 2:
Input : s = "raaaajj"

Output : ['a' , 'j', 'r' ]

Explanation :

The occurrences of each character are as shown below :

a --> 4

j --> 2

r --> 1

*/
