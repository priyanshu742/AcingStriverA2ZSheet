package BitManipulation.problems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*

Given an array nums of length n, every integer in the array appears twice except for two integers. 
Identify and return the two integers that appear only once in the array. Return the two numbers in ascending order.
For example, if nums = [1, 2, 1, 3, 5, 2], the correct answer is [3, 5], not [5, 3].

Example 1:
Input : nums = [1, 2, 1, 3, 5, 2]
Output : [3, 5]
Explanation : The integers 3 and 5 have appeared only once.

Example 2:
Input : nums = [-1, 0]
Output : [-1, 0]
Explanation : The integers -1 and 0 have appeared only once.


Constraints:
2 <= nums.length <= 105
-3*105 <= nums[i] <= 3*105
Every integer in nums appears twice except two integers.

HARD
*/

class Solution1
{    
    public int[] singleNumber(int[] nums) 
    {        
        // brute
        int n=nums.length;
        int index=0; // stores index for ans array
        int ans[]=new int[2]; // stores the unique pairs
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
                ans[index]=nums[i]; // storing the single number
                index++;
                if(index==2) // if both single numbers are found
                {
                    break;
                }
            }
        }
        if(ans[0]>ans[1]) // maintaining the ascending order
        {
            // swapping if in descending order
            int temp=ans[0]; 
            ans[0]=ans[1];
            ans[1]=temp;
        }
        // or Arrays.sort(ans); // sorts the ans array
        return ans;
    }
}

class Solution2
{    
    public int[] singleNumber(int[] nums) 
    {       
        // better (A) 
        Arrays.sort(nums); // sorts the entire array
        int n=nums.length;
        int index=0; // stores index for ans array
        int i=0; // iterator
        int ans[]=new int[2]; // stores the unique pairs
        while(i<n && index<2) // traverses until the end of the array or both the single numbers are found
        {
            if(i==n-1 || nums[i]!=nums[i+1]) // if it is the single number or the last element(which is necessarily single) 
            {
                ans[index]=nums[i]; // storing the single number
                index++;
                i++; // moving by 1
            }
            else
            {
                i=i+2;  // moving by 2
            }
        }
        return ans;
    }
}

class Solution3 
{    
    public int[] singleNumber(int[] nums) 
    {        
        // better (B)
        Map<Integer,Integer> hash=new HashMap<>(); // stores the number and their frequency
        for(int n : nums)  // traverses the entire array
        {
            hash.put(n,hash.getOrDefault(n,0)+1); // storing the number and adding/updating their frequency
        }
        int ans[]=new int[2]; // stores the unique pairs
        int index=0; // stores index for ans array
        for(int key : hash.keySet()) // traversing the keySet of hashMap
        {
            if(hash.get(key)==1) // if the element appears once in the entire array
            {
                ans[index]=key;  // storing the single number
                index++;
                if(index==2)  // if both single numbers are found
                {
                    break;
                }
                
            }
        }
        if(ans[0]>ans[1]) // maintaining the ascending order
        {
            // swapping if in descending order
            int temp=ans[0];
            ans[0]=ans[1];
            ans[1]=temp;
        }
        // or Arrays.sort(ans); // sorts the ans array
        return ans;
    }
}

class Solution4 
{    
    public int[] singleNumber(int[] nums) 
    {      
        // optimal  
        long xor=0; // stores the xor of single numbers ('1' at different bits) "long avoids int underflow"
        for(int i=0;i<nums.length;i++) // traverses the entire array
        {
            xor=xor^nums[i];
        }
        long rightMostDiffSetBit=(xor&xor-1)^xor; // extracting the rightMostDiffSetBit which is diff in both the single numbers
        int b1=0; // bucket1
        int b2=0; // bucket2
        for(int i=0;i<nums.length;i++)  // traverses the entire array
        {
            // segregating both single numbers on the basis of rightMostDiffSetBit
            if((nums[i] & rightMostDiffSetBit)!=0)
            {
                b1=b1^nums[i]; // bucket1 with 1 at rightMostDiffSetBit
            }
            else
            {
                b2=b2^nums[i]; // bucket2 with 0 at rightMostDiffSetBit
            }
        }
        if(b1<b2) // maintaining the ascending order
        {
            return new int[]{b1,b2};
        }
        return new int[]{b2,b1};
        
    }
}