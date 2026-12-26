package BitManipulation.problems;

import java.util.HashMap;
import java.util.Map;

/*

Given an array of nums of n integers. Every integer in the array appears twice except one integer. Find the number that appeared once in the array.

Example 1
Input : nums = [1, 2, 2, 4, 3, 1, 4]
Output : 3
Explanation : The integer 3 has appeared only once.

Example 2
Input : nums = [5]
Output : 5
Explanation : The integer 5 has appeared only once.


Constraints
1 <= n <= 105
-3*105 <= nums[i] <= 3*105

EASY
*/

class Solution1 
{
    public int singleNumber(int[] nums) 
    {
        // optimal
        int xor=0; // stores the xor of elements (0^a=a)
        for(int i=0;i<nums.length;i++) // traverses the entire array
        {
            xor=xor^nums[i]; // xor of every element (a^a=0)
        }
        return xor; // only single number will be left
    }
}

class Solution2 
{
    public int singleNumber(int[] nums) 
    {
        // brute
        int n=nums.length;
        for(int i=0;i<n;i++) // selects the element to check one by one
        {
            int count=0; // frequency of selected number;
            for(int j=0;j<n;j++) // traverses the entire array
            {
                if(nums[i]==nums[j]) // if the element matches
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

class Solution3 
{
    public int singleNumber(int[] nums) 
    {
        // better(A)
        int n=nums.length;
        Map<Integer,Integer> hash=new HashMap<>(); // stores the number and their frequency
        for(int i=0;i<n;i++) // traverses the entire array
        {
            hash.put(nums[i],hash.getOrDefault(nums[i],0)+1); // storing the number and adding/updating their frequency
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

class Solution4 
{
    public int singleNumber(int[] nums) 
    {
        // better(B)
        int n=nums.length;
        int maxi=nums[0]; // stores the largest element
        int mini=nums[0];  // stores the smallest element
        for(int i=0;i<n;i++) // traverses the entire array
        {
            if(maxi<nums[i]) // finding the largest element
            {
                maxi=nums[i];
            }
            if(mini>nums[i]) // finding the smallest element
            {
                mini=nums[i];
            }
        }
        int hash[]=new int[maxi-mini+1]; // hashArray with range maxi to mini
        for(int i=0;i<n;i++) // traverses the input array
        {
            hash[nums[i]-mini]++; // shifting each value by (-mini) so negative numbers map to index i>=0;
        }
        for(int i=0;i<n;i++) // traverses the input array
        {
            if(hash[nums[i]-mini]==1) // checks if shifted index has frequency 1
            {
               return nums[i];
            }
        }
        return 0;
    }
}