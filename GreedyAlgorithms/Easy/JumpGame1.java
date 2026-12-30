package GreedyAlgorithms.Easy;

/*

Given an array of integers nums, each element in the array represents the maximum jump length at that position. 
Initially starting at the first index of the array, determine if it is possible to reach the last index. 
Return true if the last index can be reached, otherwise return false.

Example 1:
Input : [2, 3, 1, 1, 4]
Output : true
Explanation : We can simply take Jump of 1 step at each index to reach the last index.

Example 2:
Input : [3, 2, 1, 0, 4]
Output : false
Explanation : No matter how you make jumps you will always reach the third index (0 base) of the array.
The maximum jump of index three is 0, So you can never reach the last index of array.


Constraints:
1 <= nums.length <= 104
0 <= nums[i] <= 105

MEDIUM
*/

class Solution1 
{
    public boolean canJump(int[] nums) 
    {
        // optimal (Standard Greedy)
        int n=nums.length; 
        int maxIndex=0; // farthest index reachable so far
        for(int i=0;i<n;i++) // traverses the array while indices remain reachable
        {
            if(i>maxIndex) // current index is unreachable
            {
                return false;
            }
            maxIndex=Math.max(maxIndex,i+nums[i]); // updates the farthest reachable index
        }
        return true;
    }
}

class Solution2
{
    public boolean canJump(int[] nums) 
    {
        // optimal (Greedy + early exit)
        int n=nums.length;
        int maxIndex=0; // farthest index reachable so far
        for(int i=0;i<n;i++) // traverses until the end is reachable or an index is unreachable
        {
            if(i>maxIndex) // current index is unreachable
            {
                return false;
            }
            maxIndex=Math.max(maxIndex,i+nums[i]);// updates the farthest reachable index
            if(maxIndex>=n-1) // early exit if the final index is  already reachable
            {
                return true;
            }
        }
        return true; // fallback for compiler
    }
}

class Solution3 
{
    public boolean canJump(int[] nums) 
    {
        // optimal (explicit greedy + early exit)
        int n=nums.length;
        int maxIndex=0; // farthest index reachable so far
        for(int i=0;i<n;i++) // traverses until the end is reachable or an index is unreachable
        {
            if(i>maxIndex) // current index is unreachable
            {
                return false;
            }
            int jumpPossible=i+nums[i]; // farthest index reachable from the current index
            if(jumpPossible>maxIndex) // updates maxIndex if we can reach farther
            {
                maxIndex=jumpPossible;
            }
            if(maxIndex>=n-1)  // early exit if the final index is  already reachable
            {
                return true;
            }
        }
        return false; // fallback for compiler
    }
}