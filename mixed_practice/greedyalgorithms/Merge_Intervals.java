package DSA.mixed_practice.greedyalgorithms;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Arrays;

public class Merge_Intervals {

    static  int[][] merge( int[][] intervals){
        //Sorting by Starting Value
        Arrays.sort(intervals, (a,b) -> a[0] - b [0]); // or  Arrays.sort(intervals, integer.compare(a[0],b[0]));

        int start = intervals[0][0];
        int end = intervals[0][1];

        ArrayList<int[]> al = new ArrayList<>();

        al.add(new int[]{start,end});

        for(int i=1;i<intervals.length;i++){
            int[] last = al.get(al.size() - 1);

            if(intervals[i][0] <= last[1]){

                last[1] = Math.max(last[1],intervals[i][1]);
            }else{
                al.add(new int[]{intervals[i][0],intervals[i][1]});
            }
        }
        return al.toArray(new int[al.size()][]);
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

        int[][] result = merge(intervals);
        System.out.println("merged intervals " + Arrays.deepToString(result));
        sc.close();
    }
}

