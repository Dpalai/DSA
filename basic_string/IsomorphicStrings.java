package DSA.basic_string;

import java.util.HashMap;
import java.util.Scanner;

public class IsomorphicStrings {

    public static boolean isIsomorphic(String s,String k){
        
        if(s.length() != k.length()){
            return false;
        }


        HashMap<Character,Character> maps = new HashMap<>();

        for(int i=0;i<s.length();i++){
            if(maps.containsKey(s.charAt(i))){
                if(maps.get(s.charAt(i)) != k.charAt(i)){
                    return false;
                }
            }

            maps.put(s.charAt(i), k.charAt(i));
        }


        HashMap<Character,Character> mapk = new HashMap<>();

        for(int i=0;i<k.length();i++){
            if(mapk.containsKey(k.charAt(i))){
                if(mapk.get(k.charAt(i)) != s.charAt(i)){
                    return false;
                }
            }

            mapk.put(k.charAt(i), s.charAt(i));
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the First String : ");
        String s=sc.next();
        System.out.println("Enter the Second String : ");
        String k=sc.next();
        boolean result=isIsomorphic(s, k);
        if(result)
        System.out.println("Strings are Isomorphic ");
        else
        System.out.println("String Are not Isomorphic !");
        sc.close();
    }
}
