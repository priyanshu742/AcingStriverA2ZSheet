package GreedyAlgorithms.SchedulingAndIntervalProblems;

import java.util.Arrays;

/*

Given an 2D array Jobs of size Nx3, where Jobs[i][0] represents JobID , Jobs[i][1] represents Deadline , Jobs[i][2] represents Profit associated with that job. 
Each Job takes 1 unit of time to complete and only one job can be scheduled at a time.
The profit associated with a job is earned only if it is completed by its deadline. 
Find the number of jobs and maximum profit.

Example 1:
Input : Jobs = [ [1, 4, 20] , [2, 1, 10] , [3, 1, 40] , [4, 1, 30] ]
Output : 2 60
Explanation : Job with JobID 3 can be performed at time t=1 giving a profit of 40.
Job with JobID 1 can be performed at time t=2 giving a profit of 20.
No more jobs can be scheduled, So total Profit = 40 + 20 => 60.
Total number of jobs completed are two, JobID 1, JobID 3.
So answer is 2 60.

Example 2:
Input : Jobs = [ [1, 2, 100] , [2, 1, 19] , [3, 2, 27] , [4, 1, 25] , [5, 1, 15] ]
Output : 2 127
Explanation : Job with JobID 1 can be performed at time time t=1 giving a profit of 100.
Job with JobID 3 can be performed at time t=2 giving a profit of 27.
No more jobs can be scheduled, So total Profit = 100 + 27 => 127.
Total number of jobs completed are two, JobID 1, JobID 3.
So answer is 2 127.


Constraints:
1 <= N <= 104
1 <= Deadline <= N
1 <= Profit <= 500

HARD
*/
class Solution 
{
    public int[] Jobscheduling(int[][] Jobs) 
    {
        // optimal
        // comparator
        Arrays.sort(Jobs,(a,b) -> // sorts in descending order of Profit
        {
            return Integer.compare(b[2],a[2]); // Higher profit first(descending)
            
        });
        int n=Jobs.length; // number of jobs
        int maxDeadLine=-1; // stores maxDeadLine of any job
        for(int i=0;i<n;i++) // traverses the entire array to find the maxDeadLine
        {
                if(maxDeadLine<Jobs[i][1]) // updates the maximumDeadline
                {
                    maxDeadLine=Jobs[i][1];
                }
        }
        int day[]=new int[maxDeadLine+1]; // 1- indexed array tracking which job is scheduled on each day
        int totalProfit=0;
        int count=0; // stores the total no. of jobs done
        for(int i=0;i<n;i++) // iterates through all jobs from highest to lowest profit
        {
            int JobDeadLine=Jobs[i][1]; // maximumDeadline of corresponding job
            for(int j=JobDeadLine;j>=1;j--) // checks backward from JobDeadLine to day 1 to find the latest empty slot
            {
                if(day[j]==0) // if the day is empty
                {
                    day[j]=Jobs[i][0]; // scheduling the job
                    count++; // increasing the jobs done
                    totalProfit=totalProfit+Jobs[i][2]; // adding the profit of the job
                    break;
                }
            }
        }
        return new int[]{count,totalProfit};
    }
}

class Solution2 
{
    public int[] Jobscheduling(int[][] Jobs) 
    {
        // optimal
        // comparator
        Arrays.sort(Jobs,(a,b) -> // sorts in descending order of Profit
        {
            if(a[2]!=b[2]) // if the profits are unequal
            {
                return Integer.compare(b[2],a[2]); // Higher profit first(descending)
            }
            return Integer.compare(a[1],b[1]); // lower deadline first (ascending) [optional]
        });
        int n=Jobs.length; // number of jobs
        int maxDeadLine=-1; // stores maxDeadLine of any job
        for(int i=0;i<n;i++) // traverses the entire array to find the maxDeadLine
        {
                if(maxDeadLine<Jobs[i][1]) // updates the maximumDeadline
                {
                    maxDeadLine=Jobs[i][1];
                }
        }
        int day[]=new int[maxDeadLine+1]; // 1- indexed array tracking which job is scheduled on each day
        int totalProfit=0;
        int count=0; // stores the total no. of jobs done
        for(int i=0;i<n;i++) // iterates through all jobs from highest to lowest profit
        {
            int JobDeadLine=Jobs[i][1]; // maximumDeadline of corresponding job
            for(int j=JobDeadLine;j>=1;j--) // checks backward from JobDeadLine to day 1 to find the latest empty slot
            {
                if(day[j]==0) // if the day is empty
                {
                    day[j]=Jobs[i][0]; // scheduling the job
                    count++; // increasing the jobs done
                    totalProfit=totalProfit+Jobs[i][2]; // adding the profit of the job
                    break;
                }
            }
        }
        return new int[]{count,totalProfit};
    }
}

class Solution3 
{
    public int[] Jobscheduling(int[][] Jobs) 
    {
        // optimal
        // comparator
        Arrays.sort(Jobs,(a,b) -> // sorts in descending order of Profit
        {
            if(a[2]!=b[2]) // if the profits are unequal
            {
                return Integer.compare(b[2],a[2]); // Higher profit first(descending)
            }
            return Integer.compare(a[1],b[1]); // lower deadline first (ascending) [optional]
        });
        int n=Jobs.length; // number of jobs
        int maxDeadLine=-1; // stores maxDeadLine of any job
        for(int i=0;i<n;i++) // traverses the entire array to find the maxDeadLine
        {
                if(maxDeadLine<Jobs[i][1]) // updates the maximumDeadline
                {
                    maxDeadLine=Jobs[i][1];
                }
        }
        int day[]=new int[maxDeadLine+1]; // 1- indexed array tracking which job is scheduled on each day
        // filling the array with 1's if any job is scheduled at day 0
        for(int i=0;i<day.length;i++) // traverses the entire array to fill with -1
        {
            day[i]=-1; //marking empty slots
        }
        int totalProfit=0;
        int count=0; // stores the total no. of jobs done
        for(int i=0;i<n;i++) // iterates through all jobs from highest to lowest profit
        {
            int JobDeadLine=Jobs[i][1]; // maximumDeadline of corresponding job
            for(int j=JobDeadLine;j>=1;j--) // checks backward from JobDeadLine to day 1 to find the latest empty slot
            {
                if(day[j]==-1) // if the day is empty
                {
                    day[j]=Jobs[i][0]; // scheduling the job
                    count++; // increasing the jobs done
                    totalProfit=totalProfit+Jobs[i][2]; // adding the profit of the job
                    break;
                }
            }
        }
        return new int[]{count,totalProfit};
    }
}