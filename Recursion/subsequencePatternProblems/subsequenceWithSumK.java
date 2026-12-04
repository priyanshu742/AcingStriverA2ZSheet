
/*

Given an array nums and an integer k. Return true if there exist subsequences such that the sum of all elements in subsequences is equal to k else false.

Example 1:
Input : nums = [1, 2, 3, 4, 5] , k = 8
Output : Yes
Explanation : The subsequences like [1, 2, 5] , [1, 3, 4] , [3, 5] sum up to 8.

Example 2:
Input : nums = [4, 3, 9, 2] , k = 10
Output : No
Explanation : No subsequence can sum up to 10.


Constraints:
1 <= nums.length <= 20
1 <= nums[i] <= 100
1 <= k <= 2000

MEDIUM
*/

class Solution 
{
    public boolean checkSubsequenceSum(int[] nums, int k) 
    {
        return check(nums,k,0,0);
    }
    public boolean check(int []nums,int k,int index,int sum)
    {
        if(index==nums.length)
        {   
            // if the subsequence sum is equal to k 
            if(sum==k)
            {
                return true;
            }
            // if the subsequence sum is not equal to k 
            return false;
        }
        sum=sum+nums[index]; // picking
        if(check(nums,k,index+1,sum)==true) // picking the first element
        {
            return true;
        }
        sum=sum-nums[index]; // dropping
        if(check(nums,k,index+1,sum)==true) // not picking the first element
        {
            return true;
        }
        return false;
    }
}