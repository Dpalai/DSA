
package DSA.basic_string;

import java.util.Scanner;

public class LargestOddNumber {

    public static String largestOddNumber(String s) {

        int i = s.length() - 1;

        while (i >= 0) {
            int digit = s.charAt(i) - '0';// it returns the int value
            //  ex- if 5,then unicode value of 5 is 53,and o is 48;
            // so 53-48 = 5; java allows charcter minus 
            // SHORTCUT 
            //[ int digit = ch - '0';  // char to int
            //char ch = (char)(digit + '0'); // int to char ]

            if (digit % 2 != 0) {
                break;
            }
            i--;
        }

        if (i < 0) {
            return "";
        }

        int start = 0;

        while (start <= i && s.charAt(start) == '0') {
            start++;
        }

        return s.substring(start, i + 1);
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        String s = sc.next();

        // Validate input
        if (!s.matches("[0-9]+")) {
            System.out.println("Invalid input! Enter digits only.");
        } else {
            String result = largestOddNumber(s);

            if (result.isEmpty()) {
                System.out.println("No odd number found.");
            } else {
                System.out.println("Largest Odd Number: " + result);
            }
        }

        sc.close();
    }
}




/*

package DSA.basic_string;

import java.util.Scanner;

public class LargestOddNumber {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        String s = sc.next();

        int i = s.length() - 1;

        while (i >= 0) {
            int digit = s.charAt(i) - '0';

            if (digit % 2 != 0) {
                break;
            }

            i--;
        }

        if (i < 0) {
            System.out.println("No odd number exists");
        } else {
            System.out.println("Largest Odd Number: " + s.substring(0, i + 1));
        }

        sc.close();
    }
}
    
*/

/*

try {
            int n= Integer.parseInt(s);
            while(n%2==0 && n>0){
                n=n/10;
            }
            if(n == 0){
                System.out.println("No odd number in this string ");
            }else{
                String str = Integer.toString(n);
                System.out.println("The Largest Odd Number is : " + str);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid Number Format !");
        }
            
        
        
        ABOVE ONE IS NOT A OPTIMAL SOLUTION BY CONVERTING TO INTEGER AS PER QUESTION
        
        */

        /*    QUESTION
        
        Given a string s, representing a large integer, the task is to return the largest-valued odd integer (as a string) that is a substring of the given string s.

The number returned should not have leading zero's. But the given input string may have leading zero. (If no odd number is found, then return empty string.)

Example 1:
Input : s = "5347"

Output : "5347"

Explanation :

The odd numbers formed by given strings are --> 5, 3, 53, 347, 5347.

So the largest among all the possible odd numbers for given string is 5347.

Example 2:
Input : s = "0214638"

Output : "21463"

Explanation :

The different odd numbers that can be formed by the given string are --> 1, 3, 21, 63, 463, 1463, 21463.

We cannot include 021463 as the number contains leading zero.

So largest odd number in given string is 21463.

*/