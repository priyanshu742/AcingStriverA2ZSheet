package GreedyAlgorithms.SchedulingAndIntervalProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/*

You are given an array intervals where intervals[i] = [startᵢ, endᵢ] represents the inclusive interval startᵢ ≤ x ≤ endᵢ.
Your task is to merge every pair of intervals that overlap and return all the non-overlapping intervals that completely cover the same ranges as the original array.
Two intervals overlap if they share at least one common point (i.e. start₂ ≤ end₁ and start₁ ≤ end₂).
Return the merged intervals in any order.

Example 1:
Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
Output: [[1,6],[8,10],[15,18]]
Explanation: [1,3] and [2,6] overlap --> merge to [1,6].

Example 2:
Input: intervals = [[1,4],[4,5]]
Output: [[1,5]]
Explanation: Because the end of [1,4] equals the start of [4,5], they are considered overlapping.


Constraints:
1 ≤ intervals.length ≤ 10⁴
intervals[i].length == 2
0 ≤ startᵢ ≤ endᵢ ≤ 10⁴

HARD
*/

class Solution1 
{
    public List<List<Integer>> merge(List<List<Integer>> intervals) 
    {
        // brute
        List<List<Integer>> res = new ArrayList<>(); // stores the merged intervals
        Collections.sort(intervals, (a, b) -> // sorts the intervals on the start value
        {
            return Integer.compare(a.get(0), b.get(0)); // ascending order
        });
        int n = intervals.size();
        for (int i = 0; i < n; i++) // traverses for every interval
        {
            int start = intervals.get(i).get(0); // start
            int end = intervals.get(i).get(1); // end
            if (!res.isEmpty() && res.get(res.size() - 1).get(1) >= end) // skip if the end of last interval in res is greater than or equal to end of current interval
            {
                continue;
            }
            for (int j = i + 1; j < n; j++) // compares with the next possible interval of i
            {
                if (end >= intervals.get(j).get(0)) // merge if the end of current end interval is greater than or equal to start of next interval (overlapping)
                {
                    end = Math.max(end, intervals.get(j).get(1)); // finds the highest end from the overlappingintervals
                }
                else // break if current end is less than start of next interval (non overlapping)
                {
                    break;
                }
            }
            List<Integer> newInterval = new ArrayList<>(); // creates the merged interval
            newInterval.add(start);
            newInterval.add(end);
            res.add(newInterval); // adds the new interval in the result
        }
        return res;
    }
}

class Solution2 
{
    public List<List<Integer>> merge(List<List<Integer>> intervals) 
    {
        // optimal
        List<List<Integer>> res=new ArrayList<>(); // stores the merged intervals
        Collections.sort(intervals,(a,b)-> // sorts the intervals on the start value
        {
            return Integer.compare(a.get(0),b.get(0));  // ascending order
        });
        int n=intervals.size();
        int start = intervals.get(0).get(0); // start of first interval
        int end = intervals.get(0).get(1); // end of first interval
        for(int i=1;i<n;i++) // traverses for every interval
        {
            if(end>=intervals.get(i).get(0)) // merge if the end is greater than or equal to start of next interval (overlapping)
            {
                end=Math.max(end,intervals.get(i).get(1)); // finds the highest end from the overlappingintervals
            }
            else  // if current end is less than start of next interval (non overlapping)
            {
                res.add(new ArrayList<>(Arrays.asList(start,end))); // add the complete merged interval
                start=intervals.get(i).get(0); // update the new start
                end=intervals.get(i).get(1); // update the new end
            }
        }
        res.add(new ArrayList<>(Arrays.asList(start,end))); // add the final merged interval
        return res;
    }
}

