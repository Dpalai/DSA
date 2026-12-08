package DSA.basic_hashing;
import java.util.HashMap;
import java.util.Scanner;

public class HighestOccuringElement {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of array : ");
        int n= sc.nextInt();
        if(n>0){
            int arr[]=new int[n];
            System.out.println("Enter the elements of Array : ");
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            HashMap<Integer,Integer> map = new HashMap<>();

            for(int i=0;i<n;i++){
                map.put(arr[i],map.getOrDefault(arr[i],0 ) +1);
            }
            // System.out.println(map.values());

            int big=0;
            int element=0;
            for(HashMap.Entry<Integer,Integer> entry:map.entrySet()){
                if(entry.getValue()>big){
                    big=entry.getValue();
                    element=entry.getKey();
                }
            }
            System.out.println("Highest occurring element: " + element);
            System.out.println("Frequency: " + big);
        }else{
            System.out.println("Enter the size of Array grater than zero !");
        }
        sc.close();
    }
}
