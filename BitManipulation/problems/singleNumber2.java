package BitManipulation.problems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*

Given an array nums where each integer in nums appears thrice except one. 
Find out the number that has appeared only once.

Example 1:
Input : nums = [2, 2, 2, 3]
Output : 3
Explanation : The integers 3 has appeared only once.

Example 2:
Input : nums = [1, 0, 3, 0, 1, 1, 3, 3, 10, 0]
Output : 10
Explanation : The integers 10 has appeared only once.


Constraints:
1 <= n <= 3*104
-231 <= nums[i] <= 231 - 1

HARD
*/

class Solution1 
{
    public int singleNumber(int[] nums) 
    {
        // brute
        for(int i=0;i<nums.length;i++) // selects the element to check one by one
        {
            int count=0; // frequency of selected number
            for(int j=0;j<nums.length;j++) // traverses the entire array
            {
                if(nums[i]==nums[j])  // if the element matches
                {
                    count++;
                }
            }
            if(count==1) // if the frequency is 1 in the entire array
            {
                return nums[i];
            }
        }
        return 0;
    }
}

class Solution2
{
    public int singleNumber(int[] nums) 
    {
        // better (A)
        Map<Integer,Integer> hash=new HashMap<>(); // stores the number and their frequency
        for(int n : nums)  // traverses the entire array
        {
            hash.put(n,hash.getOrDefault(n,0)+1); // storing the number and adding/updating their frequency
        }
        for(int key : hash.keySet()) // traversing the keySet of hashMap
        {
            if(hash.get(key)==1) // if the element appears once in the entire array
            {
                return key;
            }
        }
        return 0;
    }
}

class Solution3
{
    public int singleNumber(int[] nums) 
    {
         // better (B)
        int ans=0; // builds the single number bit by bit
        for(int bitIndex=0;bitIndex<32;bitIndex++) // checks all the bits one by one for all elements for array
        {
            int count=0;
            for(int i=0;i<nums.length;i++) // traverses the entire array
            {
                if((nums[i] & (1<<bitIndex))!=0) // if the bit (of element) is set at the current bitIndex
                {
                    count++;
                }
            }
            if(count%3==1) // if the number of set bits at that bitIndex is not a multiple of 3
            {
                ans=(ans | (1<<bitIndex)); // setting the bit for the single number
            }
        }
        return ans;
    }
}

class Solution4
{
    public int singleNumber(int[] nums) 
    {
         // better (C)
       Arrays.sort(nums); // sorts the entire array
       int n=nums.length; 
       for(int i=1;i<n;i+=3) // traverses the array from 1 to end with +3 steps at a time
       {
            if(nums[i-1]!=nums[i]) // if the middle element is not equal to its previous element
            {
                return nums[i-1];
            }
       }
       return nums[n-1]; // if the answer is still not found,then the last element is the single number
    }
}

class Solution5
{
    // nums[i] will go to ones,if not in twos
    // nums[i] will go to twos,if it is in ones
    // nums[i] will go to threes,if it is in twos
    public int singleNumber(int[] nums) 
    {
        // optimal
        int ones=0; // stores the number that appears once
        int twos=0; // stores the number that appears twice
        for(int i=0;i<nums.length;i++)
        {
            ones=(nums[i]^ones) & ~twos; // nums[i] will go to ones,if not in twos
            twos=(twos^nums[i]) & ~ones; // nums[i] will go to twos,if it is in ones
        }
        return ones; // finally stores the single number
    }
}