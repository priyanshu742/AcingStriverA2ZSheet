package GreedyAlgorithms.SchedulingAndIntervalProblems;

import java.util.Arrays;

/*

A software engineer is tasked with using the shortest job first (SJF) policy to calculate the average waiting time for each process. 
The shortest job first also known as shortest job next (SJN) scheduling policy selects the waiting process with the least execution time to run next.
You are given an array of integers bt of size n representing the burst times (execution times) of n processes.
Your task is to calculate the average waiting time for all processes when scheduled using the SJF policy. 
The waiting time of a process is the total time a process has to wait before its execution starts, which is the sum of burst times of all previously executed processes.
Return the floor of the average waiting time, i.e., the largest whole number less than or equal to the actual average.

Example 1:
Input : bt = [4, 1, 3, 7, 2]
Output : 4
Explanation : The total waiting time is 20.
So the average waiting time will be 20/5 => 4.

Example 2:
Input : bt = [1, 2, 3, 4]
Output : 2
Explanation : The total waiting time is 10.
So the average waiting time will be 10/4 => 2


Constraints:
1 <= n <= 105
1 <= bt[i] <= 105

EASY
*/

class Solution1 
{
    public long solve(int[] bt) 
    {
        // optimal
        Arrays.sort(bt); // sorts the quickest job first 
        long totalTime=0; // totalTime for all processes
        long waitingTime=bt[0]; // stores the prefixTime 
        for(int i=1;i<bt.length;i++) // traverses from 2 to the last job
        {
            totalTime=totalTime+waitingTime; // adds the current job's waitingTime to the total
            waitingTime=waitingTime+bt[i]; // increasing the waitingTime
        }
        return totalTime/bt.length; // returning the floor of average waitingTime
    }
}

class Solution2
{
    public long solve(int[] bt) 
    {
        // optimal
        Arrays.sort(bt); // sorts the quickest job first 
        long waitingTime=0; // totalTime for all processes
        long timer=0; // stores the prefixTime 
        for(int i=0;i<bt.length;i++) // traverses from first to the last job
        {
            waitingTime=waitingTime+timer;  //  adds the current job's wait time to the total
            timer=timer+bt[i]; // increasing the timer
        }
        return waitingTime/bt.length; // returning the floor of average waitingTime
    }
}