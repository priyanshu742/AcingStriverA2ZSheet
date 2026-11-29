
/*

Given an array nums and an integer k.Return the number of non-empty subsequences of nums such that the sum of all elements in the subsequence is equal to k.

Example 1:
Input : nums = [4, 9, 2, 5, 1] , k = 10
Output : 2
Explanation : The possible subsets with sum k are [9, 1] , [4, 5, 1].

Example 2:
Input : nums = [4, 2, 10, 5, 1, 3] , k = 5
Output : 3
Explanation : The possible subsets with sum k are [4, 1] , [2, 3] , [5].


Constraints:
1 <= nums.length <= 20
1 <= nums[i] <= 100
1 <= k <= 2000

EASY
*/

class Solution 
{
    public int countSubsequenceWithTargetSum(int[] nums, int k) 
    {
        return count(nums,k,0,0);
    }
    public int count(int nums[],int k,int index,int sum)
    {
        if(index==nums.length)
        {
            // if the subsequence sum is equal to k
            if(sum==k)
            {
                return 1;
            }
            // if the subsequence sum is not equal to k
            return 0;
        }
        sum=sum+nums[index]; // selecting
        int left=count(nums,k,index+1,sum);  // picking the current element
        sum=sum-nums[index]; // dropping 
        int right=count(nums,k,index+1,sum); // not picking the first element
        return left+right;
    }
}