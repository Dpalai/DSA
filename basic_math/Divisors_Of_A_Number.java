package DSA.basic_math;

import java.util.Arrays;
import java.util.Scanner;

public class Divisors_Of_A_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number : ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int count = 0;
        if(n >0){
            for (int i = 1; i*i <= n; i++) {
                if (n % i == 0) {
                    arr[count] = i;
                    count++;        // TC =(O(sqrt n + dlogd)), SC= O(n)
                    if(i!=n/i){
                        arr[count]=n/i;
                        count++;
                    }
                }
            }

            System.out.println("Divisors are:");

            Arrays.sort(arr,0,count);
            String c=(Arrays.toString(Arrays.copyOf(arr, count)));
            System.out.println(c);
        }else{
            System.out.println("Enter a positive number ");
        }
        sc.close();
    }
}

// Also if we want to allocate the space of array -
// - dynamically then we can use arraylist .
//  ArrayList<Integer> arr= new ArrayList<>;

/*

        ArrayList<Integer> arr = new ArrayList<>();

        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                arr.add(i);

                if (i != n / i) {
                    arr.add(n / i);
                }
            }
        }

        Collections.sort(arr);

        System.out.println("Divisors are:");
        System.out.println(arr);
        
        */
/*


public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number : ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int count = 0;

        for (int i = 1; i <= n; i++) {       // Tc= O(n) , SC=O(n)
            if (n % i == 0) {
                arr[count] = i;
                count++;
            }
        }

        System.out.println("Divisors are:");

        System.out.println(Arrays.toString(Arrays.copyOf(arr, count)));

        sc.close();
    }
        
    */