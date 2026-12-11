package DSA.basic_string;

import java.util.Scanner;

public class RotateString {

    /* 
    public static boolean isRotated(String s,String r){
        if(s.length() != r.length()){
            return false;
        }
        String m=s+s;
        int n= s.length();  
        for(int i=0;i<n;i++){
            if(r.equals(m.substring(i, i+n))){
                return true;
            }
        }
        return false;                        // TC = O(n²)
                                        // Axulary space = O(n)

    }
        */

    public static boolean isRotated(String s,String r){
        if(s.length() != r.length()){
            return false;
        }
        String m = s+s;
        return m.contains(r);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String : ");
        String s=sc.next();
        System.out.println("Enter the Rotated string : ");
        String r=sc.next();

        boolean result = isRotated(s,r);
        if(result)
            System.out.println("true");
        else
            System.out.println("False");
        sc.close();
    }
}
