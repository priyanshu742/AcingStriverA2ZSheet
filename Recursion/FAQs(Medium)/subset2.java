import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/*

Given an integer array nums, which can have duplicate entries, provide the power set.
Duplicate subsets cannot exist in the solution set. Return the answer in any sequence.

Example 1:
Input : nums = [1, 2, 2]
Output : [ [ ] , [1] , [1, 2] , [1, 2, 2] , [2] , [2, 2] ]

Example 2:
Input : nums = [1, 2]
Output : [ [ ], [1] , [2] , [1, 2] ]


Constraints:
1 <= nums.length <= 10
-10 <= nums[i] <= 10

MEDIUM
*/

class Solution1
{
    public List<List<Integer>> subsetsWithDup(int[] nums) 
    {
        Arrays.sort(nums);
        List<Integer> currentSet=new ArrayList<>();
        Set<List<Integer>> powerSet=new HashSet<>();
        generator(nums,currentSet,powerSet,0);
        return (new ArrayList<>(powerSet));   
    }
    public void generator(int nums[],List<Integer> currentSet,Set<List<Integer>> powerSet,int index)
    {
        if(index==nums.length)
        {
            powerSet.add(new ArrayList<>(currentSet));
            return ;
        }
        currentSet.add(nums[index]);
        generator(nums,currentSet,powerSet,index+1);
        currentSet.remove(currentSet.size()-1);
        generator(nums,currentSet,powerSet,index+1);
    }
}

class Solution2
{
    public List<List<Integer>> subsetsWithDup(int[] nums) 
    {
        Arrays.sort(nums);
        List<Integer> currentSet=new ArrayList<>();
        List<List<Integer>> powerSet=new ArrayList<>();
        generator(nums,currentSet,powerSet,0);
        return powerSet;   
    }
    public void generator(int nums[],List<Integer> currentSet,List<List<Integer>> powerSet,int index)
    {
        if(index==nums.length)
        {
            powerSet.add(new ArrayList<>(currentSet));
            return ;
        }
        currentSet.add(nums[index]);
        generator(nums,currentSet,powerSet,index+1);
        currentSet.remove(currentSet.size()-1);
        while(index<nums.length-1 && nums[index]==nums[index+1])
        {
            index++;
        }
        generator(nums,currentSet,powerSet,index+1);
    }
}

class Solution3
{
    public List<List<Integer>> subsetsWithDup(int[] nums) 
    {
        Arrays.sort(nums);
        List<Integer> currentSet=new ArrayList<>();
        List<List<Integer>> powerSet=new ArrayList<>();
        generator(nums,currentSet,powerSet,0);
        return powerSet;   
    }
    public void generator(int nums[],List<Integer> currentSet,List<List<Integer>> powerSet,int index)
    {
        powerSet.add(new ArrayList<>(currentSet));
        for(int i=index;i<nums.length;i++)
        {
            if(i>index && nums[i]==nums[i-1])
            {
                continue;
            }
            currentSet.add(nums[i]);
            generator(nums,currentSet,powerSet,i+1);
            currentSet.remove(currentSet.size()-1);
        }
    }
}