package DSA.basic_string;

import java.util.Scanner;

public class LongestCommonPrefix {

public static String lcp(String[] str) {

    if(str.length == 0) {
        return "";
    }
    for(int i = 0; i < str[0].length(); i++) {
        char ch = str[0].charAt(i);
        for(int j = 1; j < str.length; j++) {
            if(i >= str[j].length() || str[j].charAt(i) != ch) {
                return str[0].substring(0, i);
            }
        }
    }
    return str[0];
}
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of Array : ");
        int n= sc.nextInt();
        String[] str=new String[n];
        System.out.println("Enter the names : ");
        for(int i=0;i<n;i++){
            str[i]=sc.next();
        }
        String result = lcp(str);
        System.out.println("Longest Common Prefix is : "+result);
        
    }
}

/*

Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string "".

Example 1:
Input : str = ["flowers" , "flow" , "fly", "flight" ]

Output : "fl"

Explanation :

All strings given in array contains common prefix "fl".

Example 2:
Input : str = ["dog" , "cat" , "animal", "monkey" ]

Output : ""

Explanation :

There is no common prefix among the given strings in array.

*/
