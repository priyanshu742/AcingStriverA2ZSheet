package GreedyAlgorithms.SchedulingAndIntervalProblems;

import java.util.Arrays;

/*

Given one meeting room and N meetings represented by two arrays, start and end,
where start[i] represents the start time of the ith meeting and end[i] represents the end time of the ith meeting, 
determine the maximum number of meetings that can be accommodated in the meeting room if only one meeting can be held at a time. 
A meeting starting at the same time another meeting ends is considered overlapping.

Example 1:
Input : Start = [1, 3, 0, 5, 8, 5] , End = [2, 4, 6, 7, 9, 9]
Output : 4
Explanation : The meetings that can be accommodated in meeting room are (1,2) , (3,4) , (5,7) , (8,9).

Example 2:
Input : Start = [10, 12, 20] , End = [20, 25, 30]
Output : 1
Explanation : Given the start and end time, only one meeting can be held in meeting room.


Constraints:
1 <= N <= 105
0 <= start[i] < end[i] <= 105

MEDIUM
*/
class Solution 
{
    public int maxMeetings(int[] start, int[] end) 
    {
        // optimal
        int n=start.length; // no . of meetings  available
        int timings[][]=new int[n][2]; // stores the start end time of a meeting in pairs
        for(int i=0;i<n;i++) // traverses the entire start and end array
        {
            timings[i][0]=start[i]; // timings(start,...)
            timings[i][1]=end[i]; // timings(...,end)
        }
        //comparator
        Arrays.sort(timings,(a,b) -> // sorts meetings in ascending order of end time
        {
            return Integer.compare(a[1],b[1]); // ascending order of end time
        });
        int count=1; // counts the total no. of meetings scheduled (first meeting is already counted)
        int occupiedTill=timings[0][1]; // stores the end time of the last scheduled meeting
        for(int i=1;i<n;i++) // traverses the timings arrray
        {
            if(occupiedTill<timings[i][0]) // checks if the meeting starts after the previous meeting end time
            {
                count++; // increases  the no. of meetings
                occupiedTill=timings[i][1]; // updates  when the room will next be free
            }
        }
        return count;
    }
}