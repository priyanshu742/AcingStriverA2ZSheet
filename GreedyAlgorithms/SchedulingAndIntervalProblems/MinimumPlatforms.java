package GreedyAlgorithms.SchedulingAndIntervalProblems;

import java.util.Arrays;

/*

Given the arrival and departure times of all trains reaching a particular railway station, 
determine the minimum number of platforms required so that no train is kept waiting. Consider all trains arrive and depart on the same day.
In any particular instance, the same platform cannot be used for both the departure of one train and the arrival of another train, necessitating the use of different platforms in such cases.
Note: Time intervals are in the minutes , Leading zeros for minutes less than 1000 are optional (e.g., 0900 is the same as 900).

Example 1:
Input : Arrival = [900, 940, 950, 1100, 1500, 1800] , Departure = [910, 1200, 1120, 1130, 1900, 2000]
Output : 3
Explanation : The first , second , fifth number train can use the platform 1.
The third and sixth train can use the platform 2.
The fourth train will use platform 3.
So total we need 3 different platforms for the railway station so that no train is kept waiting.

Example 2:
Input : Arrival = [900, 1100, 1235] , Departure = [1000, 1200, 1240]
Output : 1
Explanation : All the three trains can use the platform 1.
So we required only 1 platform.


Constraints:
1 <= N <= 105
0000 <= Arrival[i] <= Departure[i] <= 2359

MEDIUM
*/

class Solution1 
{
    public int findPlatform(int[] arrival, int[] departure) 
    {
        // brute
        int n=arrival.length;  // total no. of trains
        int timings[][]=new int[n][2]; // stores the arrival time and departure time of each train
        for(int i=0;i<n;i++) // constructs the timings array (arrival,departure)
        {
            timings[i][0]=arrival[i]; // (arrival,...)
            timings[i][1]=departure[i]; // (....., departing)
        }
        Arrays.sort(timings,(a,b) -> // sorts the timings array in ascending order of arrival
        {
            return Integer.compare(a[0],b[0]); // ascending order
        });
        int platforms=0; // maximum no. of platforms used
        int occupiedTill[]=new int[n+1]; // stores the occupancy time of each platforms
        for(int i=0;i<n;i++) // traverses all the trains
        {
            int flag=1; // if the train has not been assigned to any platform yet
            for(int j=0;j<platforms;j++) // checks the occupancy of all available platforms
            {
                if(occupiedTill[j+1]<timings[i][0]) // if the platfor is empty at the arrival time of the train
                {
                    occupiedTill[j+1]=timings[i][1]; // update the occupancy of that platform
                    flag=0; // mark train as assigned to a plaform
                    break; // stop checking once a free platform is found
                }
            }
            if(flag==1) // if no existing plaform was free
            {
                platforms++; // create a new plaform
                occupiedTill[platforms]=timings[i][1]; ; // set the departure time for newly added platform
            }
        }
        return platforms;
    }
}

class Solution2
{
    public int findPlatform(int[] arrival, int[] departure) 
    {
        // brute
        int n=arrival.length; // total no. of trains
        int maxCount=0; // maximum no. of platforms used
        for(int i=0;i<n;i++) // traverses for all the trains
        {
            int count=0; // counts the intersection
            int point=arrival[i]; // arrival time of current train
            for(int j=0;j<n;j++) // traverses for all the trains
            {
                if(point>=arrival[j] && point<=departure[j]) // checks if train j is at the station at point
                {
                   count++; // increases the platforms required at that moment
                }
                maxCount=Math.max(maxCount,count);  // tracks the maximum no. of platforms used at any instant
            }
        }
        return maxCount;
    }
}

class Solution3
{
    public int findPlatform(int[] arrival, int[] departure) 
    {
        // optimsl
        Arrays.sort(arrival); // sorts the arrival time 
        Arrays.sort(departure); // sorts the departure time 
        int i=0; // iterator for arrival array
        int j=0; // iterator for departure array
        int count=0; // no. of platforms currently used
        int maxCount=0; /// maximum no of platforms used
        while(i<arrival.length) // works till all the trains are arriving
        {
            if(arrival[i]<=departure[j]) // if the arrival of next train is before or at the departure of any train
            {
                count++; // increases the platforms required at that moment
                i++; // moves to the arrival time of next train
            }
            else // if the arrival of next train is after departure of current departing train
            {
                count--; // decreases the platforms required at that moment
                j++; // moves to the departure time of next train
            }
            maxCount=Math.max(maxCount,count); // tracks the maximum no. of platforms used at any instant
        }
        return maxCount; 
    }
}