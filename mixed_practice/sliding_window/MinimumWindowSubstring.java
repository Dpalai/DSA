package DSA.mixed_practice.sliding_window;

import java.util.Scanner;
// leet code 76
public class MinimumWindowSubstring {

    static String minWinSubstring(String s, String t){
        if(t.length() > s.length()){
            System.out.println("Enter a valid target String !");
            return "";
        }

        int need[] = new int[128]; // BEACUSE WE WORKING WITH ALL CASE CHARCTER (ASCII VALUES)
        int window[] = new int[128];

        int required = 0;

        for(int i=0;i<t.length();i++){
            char ch = t.charAt(i);
            need[ch]++;
        }

        for(int i=0;i<128;i++){
            if(need[i] > 0){
                required++;
            }
        }
        
        int minLeng = Integer.MAX_VALUE;
        int current = 0;
        int left =0;
        int startIndex=0;

        for(int right=0;right<s.length();right++){

            char ch = s.charAt(right);
            window[ch]++;

            if(need[ch] >0 && window[ch] == need [ch]){
                current++;
            }

            while(required == current){

                int currentWindow = right - left+1;

                if(currentWindow < minLeng){
                    minLeng = currentWindow;
                    startIndex = left;
                }

                char leftChar = s.charAt(left);
                window[leftChar]--;

                if(need[leftChar] > 0 && window[leftChar] < need[leftChar] ){
                    current--;
                }
                left++;
            }
        }

        if(minLeng == Integer.MAX_VALUE){
            return "";
        }
        return s.substring(startIndex, startIndex+minLeng);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String : ");
        String s = sc.next();
        System.out.println("Enter the target String : ");
        String t = sc.next();

        String result = minWinSubstring(s,t);

        System.out.println("Minimun Window SubString is : "+result );
        System.out.println("Minimum Length : "+result.length());
        sc.close();
    }
}
