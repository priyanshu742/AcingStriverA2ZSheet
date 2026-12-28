package Recursion.implementationProblems;

import java.util.ArrayList;
import java.util.List;

/*

Given an array of integers nums of unique elements. Return all possible subsets (power set) of the array.
Do not include the duplicates in the answer.

Example 1:
Input : nums = [1, 2, 3]
Output : [ [ ] , [1] , [2] , [1, 2] , [3] , [1, 3] , [2, 3] , [1, 2 ,3] ]

Example 2:
Input : nums = [1, 2]
Output : [ [ ] , [1] , [2] , [1,2] ]


Constraints:
1 <= nums.length <= 10
-10 <= nums[i] <= 10

EASY
*/

class Solution1 
{
    public List<List<Integer>> powerSet(int[] nums) 
    {
        // optimal
        // using recursion 
        List<Integer> currentSubset=new ArrayList<>(); // stores the currentSubset
        List<List<Integer>> powerSet=new ArrayList<>(); // stores all the subsets
        generateSubset(nums,0,currentSubset,powerSet);
        return powerSet;
    }
    public void generateSubset(int[] nums,int index,List<Integer> currentSubset,List<List<Integer>> powerSet) // generates all the subset
    {
        if(index>=nums.length)  // base case : decision made for every element
        {
            powerSet.add(new ArrayList<> (currentSubset));   // add a deep copy of the currentSubset to our final List
            return ;
        }
        // include the current element
        currentSubset.add(nums[index]);
        generateSubset(nums,index+1,currentSubset,powerSet);
        // exclude the current element
        currentSubset.remove(currentSubset.size()-1); // undo the inclusion (backTracking)
        generateSubset(nums,index+1,currentSubset,powerSet);
    } 
}

class Solution2 
{
    public List<List<Integer>> powerSet(int[] nums) 
    {
        // optimal
        // bit manipulation
        int n=nums.length; // length of array
        int subsets=(1<<n); // total no. of subsets possible
        List<List<Integer>> powerSubset=new ArrayList<>(); // stores all the subsets
        for(int i=0;i<subsets;i++) // works for generating all subsets
        {
            List<Integer> currentSubset=new ArrayList<>(); // stores the current subset
            for(int j=0;j<n;j++) // checks each bit position/array index
            {
                if((i & (1<<j))!=0) // checks if the 'j'th bit of i is set
                {
                    currentSubset.add(nums[j]); // adds the corresponding element if the bit is set
                }
            }
            powerSubset.add(currentSubset); // adds the current subset
        }
        return powerSubset;
    }
}