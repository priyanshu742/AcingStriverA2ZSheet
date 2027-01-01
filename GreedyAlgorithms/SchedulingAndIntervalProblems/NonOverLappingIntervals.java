package GreedyAlgorithms.SchedulingAndIntervalProblems;

import java.util.Arrays;

/*

Given an array of N intervals in the form of (start[i], end[i]), where start[i] is the starting point of the interval and end[i] is the ending point of the interval, 
return the minimum number of intervals that need to be removed to make the remaining intervals non-overlapping.

Note:
Intervals which only touch at a point are also considered as non-overlapping. For example, [1, 3] and [3, 4] are non-overlapping.

Example 1:
Input : Intervals = [ [1, 2] , [2, 3] , [3, 4] ,[1, 3] ]
Output : 1
Explanation : You can remove the interval [1, 3] to make the remaining interval non overlapping.

Example 2:
Input : Intervals = [ [1, 3] , [1, 4] , [3, 5] , [3, 4] , [4, 5] ]
Output : 2
Explanation : You can remove the intervals [1, 4] and [3, 5] and the remaining intervals becomes non overlapping.


Constraints:
1 <= Intervals.length <= 105
0 <= start[i] < end[i] <= 105
Intervals[i].length = 2

EASY
*/
class Solution1
{
    public int MaximumNonOverlappingIntervals(int[][] intervals) 
    {
        // optimal
        Arrays.sort(intervals,(a,b) -> // sorts interval in ascending order of end 
        {
            return Integer.compare(a[1],b[1]); // ascending order
        });
        int count=0; // stores minimum no. of removed intervals
        int occupiedTill=intervals[0][1]; // stores the end  of last valid interval
        for(int i=1;i<intervals.length;i++) // traverses from second to last interval
        {
            if(occupiedTill>intervals[i][0]) // checks if the current interval starts  before the last kept interval ends 
            {
                count++; // removes the current overlapping interval
            }
            else  // if no overlap,keeps the current interval
            {
                occupiedTill=intervals[i][1];  // updates the end to current interval's end
            }
        }
        return count; // returns the minimum number of removed intervals
       
    }
}

class Solution2
{
    public int MaximumNonOverlappingIntervals(int[][] intervals) 
    {
        // optimal
        Arrays.sort(intervals,(a,b) -> // sorts interval in ascending order of end 
        {
            return Integer.compare(a[1],b[1]); // ascending order
        });
        int count=1; // counts the total no. of non overlapping (first interval is already counted)
        int occupiedTill=intervals[0][1]; // stores the end  of  last non-overalapping interval
        for(int i=1;i<intervals.length;i++) // traverses from second to last interval
        {
            if(occupiedTill<=intervals[i][0])  // checks if the current interval starts  after the previous interval end 
            {
                occupiedTill=intervals[i][1];  // updates the end to current interval's end
                count++;  // increases  the no. of NonOverlappingIntervals
            }
        }
        return intervals.length-count; // total intervals - MaximumNonOverlappingIntervals =minimum overlapping intervals
    }
}