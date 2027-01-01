package GreedyAlgorithms.SchedulingAndIntervalProblems;

import java.util.ArrayList;

/*

Given a 2D array Intervals, where Intervals[i] = [start[i], end[i]] represents the start and end of the ith interval, 
the array represents non-overlapping intervals sorted in ascending order by start[i]. 
Given another array newInterval, where newInterval = [start, end] represents the start and end of another interval, 
merge newInterval into Intervals such that Intervals remain non-overlapping and sorted in ascending order by start[i].
Return Intervals after the insertion of newInterval.

Example 1:
Input : Intervals = [ [1, 3] , [6, 9] ] , newInterval = [2, 5]
Output : [ [1, 5] , [6, 9] ]
Explanation : After inserting the newInterval the Intervals array becomes [ [1, 3] , [2, 5] , [6, 9] ].
So to make them non overlapping we can merge the intervals [1, 3] and [2, 5].
So the Intervals array is [ [1, 5] , [6, 9] ].

Example 2:
Input : Intervals = [ [1, 2] , [3, 5] , [6, 7] , [8,10] ] , newInterval = [4, 8]
Output : [ [1, 2] , [3, 10] ]
Explanation : The Intervals array after inserting newInterval is [ [1, 2] , [3, 5] , [4, 8] , [6, 7] , [8, 10] ].
We merge the required intervals to make it non overlapping.
So final array is [ [1, 2] , [3, 10] ].


Constraints:
0 <= Intervals.length <= 105
0 <= start[i] < end[i] <= 107
0 <= start < end <= 107
Intervals[i].length = 2
newInterval.length = 2

HARD
*/

class Solution1 
{
    public int[][] insertNewInterval(int[][] Intervals, int[] newInterval) 
    {
        int n=Intervals.length; // total length of the intervals 
        ArrayList<int[]> res=new ArrayList<>(); // stores the resultant array
        int i=0;
        while(i<n && Intervals[i][1]<newInterval[0]) //adds all the intervals whose end is less than new intervals start
        {
            res.add(Intervals[i]);
            i++;
        }
      
        while(i<n && Intervals[i][0]<=newInterval[1]) // merges all overlapping intervals where start is less than or equal to new Interval's end
        {
            newInterval[0]=Math.min(newInterval[0],Intervals[i][0]); // finds the lowest start from the overlappingintervals
            newInterval[1]=Math.max(newInterval[1],Intervals[i][1]); // finds the highest end from the overlappingintervals
            i++;
        }
        res.add(newInterval);  // adds the new modified interval
        while(i<n)  // stores all the interval which are after the new intervals end
        {
            res.add(Intervals[i]);
            i++;
        }
        return res.toArray(new int[res.size()][]); // converting arraylist to resultant array
       
    }
}

class Solution2
{
    public int[][] insertNewInterval(int[][] Intervals, int[] newInterval) 
    {
        // optimal
        ArrayList< int[]>  res=new ArrayList<>(); // stores the resultant array
        int n=Intervals.length; // total length of the intervals 
        int left=findLeftBoundary(Intervals,newInterval[0]); // finds the boundary whose end is greater than or equal to newInterval's start
        for(int i=0;i<left;i++) // adds all the intervals whose end is less than new intervals start
        {
            res.add(Intervals[i]);
        }
        int right=findRightBoundary(Intervals,newInterval[1]); // finds the boundary where interval start is less than or equal to newInterval's end
        while(left<=right) // finding the lowest start and highest end of overlapping intervals
        {
            newInterval[0]=Math.min(newInterval[0],Intervals[left][0]); // finds the lowest start from the overlappingintervals
            newInterval[1]=Math.max(newInterval[1],Intervals[left][1]); // finds the highest end from the overlappingintervals
            left++;
        }
        res.add(newInterval); // adds the new modified interval
        for(int i=right+1;i<n;i++) // stores all the interval which are after the new intervals end
        {
            res.add(Intervals[i]);
        }
        return res.toArray(new int[res.size()][]); // converting arraylist to resultant array
        
    }
    public int findLeftBoundary(int[][] Intervals,int startTarget) // finds the first interval where end is greater than or equal to intervalStart
    {
        int low=0; // first index
        int high=Intervals.length-1; // last index
        int ans=Intervals.length; // default if all intervals end strictly before newinterval's start)
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(Intervals[mid][1]<startTarget) // if the interval end is less than new interval start
            {
                low=mid+1; // moves upwards
            }
            else // if the interval end is greater than or equal to new interval start
            {
                ans=mid; // can be our starting point
                high=mid-1; // moves downwards
            }
        }
        return ans;
    }
    public int findRightBoundary(int[][] Intervals,int  endTarget) // finds the last interval where start is less than or equal to new interval's end
    {
        int low=0; // first index
        int high=Intervals.length-1;  // last index
        int ans=-1; // default if all intervals start strictly after newIntervals end
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(Intervals[mid][0]<=endTarget) // if the interval start is less than or equal to  new interval end
            {
                ans=mid; // can be our ending point
                low=mid+1; // moves upwards
            }
            else // if the interval start is greater than new interval end
            {
                high=mid-1;   // moves downwards
            }
        }
        return ans;
    }
}

class Solution3 
{
    public int[][] insertNewInterval(int[][] Intervals, int[] newInterval) 
    {
        // optimal
        int n=Intervals.length; // total length of the intervals 
        int left=findLeftBoundary(Intervals,newInterval[0]); // finds the boundary whose end is greater than or equal to newInterval's start
        int right=findRightBoundary(Intervals,newInterval[1]); // finds the boundary where interval start is less than or equal to newInterval's end
        int [][]res=new int[n-(right-left)][2]; // stores the resultant array
        int index=0; 
        for(int i=0;i<left;i++) // adds all the intervals whose end is less than new intervals start
        {
            res[index]=Intervals[i];
            index++;
        }
        while(left<=right) // finding the lowest start and highest end of overlapping intervals
        {
            newInterval[0]=Math.min(newInterval[0],Intervals[left][0]); // finds the lowest start from the overlappingintervals
            newInterval[1]=Math.max(newInterval[1],Intervals[left][1]); // finds the highest end from the overlappingintervals
            left++;
        }
        res[index]=newInterval;
        index++;
        for(int i=right+1;i<n;i++) // stores all the interval which are after the new intervals end
        {
            res[index]=Intervals[i];
            index++;
        }
        return res;
        
    }
    public int findLeftBoundary(int[][] Intervals,int startTarget) // finds the first interval where end is greater than or equal to intervalStart
    {
        int low=0; // first index
        int high=Intervals.length-1; // last index
        int ans=Intervals.length; // default if all intervals end strictly before newinterval's start)
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(Intervals[mid][1]<startTarget) // if the interval end is less than new interval start
            {
                low=mid+1; // moves upwards
            }
            else // if the interval end is greater than or equal to new interval start
            {
                ans=mid; // can be our starting point
                high=mid-1; // moves downwards
            }
        }
        return ans;
    }
    public int findRightBoundary(int[][] Intervals,int  endTarget) // finds the last interval where start is less than or equal to new interval's end
    {
        int low=0; // first index
        int high=Intervals.length-1;  // last index
        int ans=-1; // default if all intervals start strictly after newIntervals end
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(Intervals[mid][0]<=endTarget) // if the interval start is less than or equal to  new interval end
            {
                ans=mid; // can be our ending point
                low=mid+1; // moves upwards
            }
            else // if the interval start is greater than new interval end
            {
                high=mid-1;   // moves downwards
            }
        }
        return ans;
    }
}