package DSA.mixed_practice.greedyalgorithms;

import java.util.Arrays;
import java.util.Scanner;
// LEET CODE _ 435
public class Non_OverlapingIntervals {

    static int eraseOverlapIntervals( int[][] intervals){

        if(intervals.length == 0){
            return 0;
        }

        //sorting by Ending Value
        Arrays.sort(intervals, (a,b) -> a[1] - b[1]);

        int end = intervals[0][1];
        int count = 0;
        
        for(int i = 1;i<intervals.length;i++){
            if(intervals[i][0] >= end){
                end = intervals[i][1];
            }else{
                count++;
            }
        }
        return count;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of 2D arra( only no. of rows ) ) : ");
        int r = sc.nextInt();
    
        System.out.println("Enter the Elments of 2D array row Wise :  ");

        int[][] intervals = new int[r][2];

        for(int i=0;i<r;i++){
            for(int j =0 ;j<2;j++){
                intervals[i][j] = sc.nextInt();
            }
        }

        int result = eraseOverlapIntervals(intervals);
        System.out.println("The Number of Overlaping Intervals Ar : " + result);
        sc.close();
    }
}

/*

	Complexity

Sorting	                    O(n log n)
Traversing	                O(n)
Total time	                O(n log n)
Auxiliary space	            Depends on Java's sorting implementation

*/