package DSA.basic_hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SecondHighestOccuringElement {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of Array : ");
        int n=sc.nextInt();

        int arr[]=new int[n];
        System.out.println("Enter elements of Array : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        
        Map<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<n;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0) +1);
        }
        // System.out.println(map);
        int big=0;
        int element=0;
        int secBig=0;
        int secElement=0;

        for(HashMap.Entry<Integer,Integer> entry : map.entrySet()){

            int freq = entry.getValue();
            int key = entry.getKey();

            if(freq > big){
                secBig = big;
                secElement = element;

                big = freq;
                element = key;

            }else if(freq > secBig && freq < big){
                secBig = freq;
                secElement = key;

            }else if(freq == secBig && freq > 0){
                secElement = Math.min(secElement, key);
            }
        }
        if(secBig == 0){
            System.out.println(-1);
        }else{
            System.out.println(secElement);
        }
        System.out.println("Highest frequency : "+big);
        System.out.println("Highest element : "+element);
        System.out.println("Second Highest frequency : "+secBig);
        System.out.println("Second Highest element : "+secElement);
        sc.close();
    }
}


/*

Given an array of n integers, find the second most frequent element in it.

If there are multiple elements that appear second most frequent times, find the smallest of them.

If second most frequent element does not exist return -1.

Example 1:
Input: arr = [1, 2, 2, 3, 3, 3]

Output: 2

Explanation:

The number 2 appears the second most (2 times) and number 3 appears the most(3 times). 

Example 2:
Input: arr = [4, 4, 5, 5, 6, 7]

Output: 6

Explanation:

Both 6 and 7 appear second most times, but 6 is smaller.

Example 3:
Input: arr = [10, 9 ,7, 7]

Output:
9

*/