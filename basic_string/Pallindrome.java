package DSA.basic_string;

import java.util.Scanner;

public class Pallindrome {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string:");
        String s = sc.nextLine();

        int n = s.length();           // tc= O(n),sc= O(n)
        char[] rev = new char[n];

        for (int i = 0; i < n; i++) {
            rev[i] = s.charAt(n - 1 - i);
        }
        String result = new String(rev);

        if(result.equals(s)){
            System.out.println(s + " is Pallindrome");
        }else{
            System.out.println(s + " is not Pallindrome ");
        }

        sc.close();
    }
}

/*         Using Two Pointer(tc=O(n),sc=O(1))

boolean isPalindrome = true;

for (int i = 0; i < n / 2; i++) {
    if (s.charAt(i) != s.charAt(n - 1 - i)) {
        isPalindrome = false;
        break;
    }
}
    
*/
