package DSA.basic_hashing;
import java.util.HashMap;
import java.util.Scanner;

public class SumOfHAndLFrequency {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of Array : ");
        int n= sc.nextInt();
        if(n>0){
            int arr[]=new int[n];
            System.out.println("Enter the elements : ");
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }

            HashMap<Integer,Integer> map = new HashMap<>();

            for(int i=0;i<n;i++){
                map.put(arr[i],map.getOrDefault(arr[i],0) +1);
            }
            /*

            int big=0;
            for(HashMap.Entry<Integer,Integer> entry :map.entrySet()){
                if(entry.getValue()>big){
                    big=entry.getValue();
                }
            }
            int small=n;
            for(HashMap.Entry<Integer,Integer> entry :map.entrySet()){
                if(entry.getValue()<small){
                    small=entry.getValue();
                }
            }

            */   //here above section we are checking two times using the loop , we can
            //  optimize by following way

            int big =0;
            int small=n;

            for(HashMap.Entry<Integer,Integer> entry : map.entrySet()){
                int freq = entry.getValue();

                if(freq > big){
                    big = freq;
                }
                if(freq < small){
                    small = freq;
                }

            }
            int sum=big+small;
            System.out.println("Sum of Highest and lowest Frequency is "+sum);
        }else{
            System.out.println("Enter the Array size grater than zero !");
        }
        sc.close();
    }
}

/*                 QUESTION

Given an array of n integers, find the sum of the frequencies of the highest occurring number and lowest occurring number.

Example 1:
Input: arr = [1, 2, 2, 3, 3, 3]

Output: 4

Explanation: The highest frequency is 3 (element 3), and the lowest frequency is 1 (element 1). Their sum is 3 + 1 = 4.

Example 2:
Input: arr = [4, 4, 5, 5, 6]

Output: 3

Explanation: The highest frequency is 2 (elements 4 and 5), and the lowest frequency is 1 (element 6). Their sum is 2 + 1 = 3.

*/
