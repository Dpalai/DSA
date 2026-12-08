package DSA.basic_string;

import java.util.Scanner;

public class ReverseAString {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String : ");
        String s=sc.nextLine();
        int n= s.length();
        if(n>0){
            char arr[]=s.toCharArray();
            char temp;
            for(int i=0;i<(n/2);i++){
                temp=arr[i];
                arr[i]=arr[n-1-i];
                arr[n-1-i]=temp;
            }
            System.out.println(new String(arr));
        }else{
            System.out.println("Enter a valid String : ");
        }
        sc.close();

    }
}


/*         Reverse String in-place using O(1) extra memory


package DSA.basic_string;

import java.util.Scanner;
import java.util.Arrays;

public class ReverseAString {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of character array:");
        int n = sc.nextInt();

        char[] s = new char[n];

        System.out.println("Enter the characters:");
        for (int i = 0; i < n; i++) {
            s[i] = sc.next().charAt(0);
        }

        // Reverse the array in-place
        for (int i = 0; i < n / 2; i++) {
            char temp = s[i];
            s[i] = s[n - 1 - i];
            s[n - 1 - i] = temp;
        }

        System.out.println("Reversed array: " + Arrays.toString(s));

        sc.close();
    }
}

*/

/*
           USing Extra Array
           
           package DSA.basic_string;

import java.util.Scanner;

public class ReverseUsingAnotherArray {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string:");
        String s = sc.nextLine();

        int n = s.length();
        char[] rev = new char[n];

        for (int i = 0; i < n; i++) {
            rev[i] = s.charAt(n - 1 - i);
        }

        System.out.println("Reversed string: " + new String(rev));

        sc.close();
    }
}
    
*/
