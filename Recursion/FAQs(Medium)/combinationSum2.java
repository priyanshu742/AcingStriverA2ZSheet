import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/*



Given collection of candidate numbers (candidates) and a integer target.
Find all unique combinations in candidates where the sum is equal to the target.
There can only be one usage of each number in the candidates combination and return the answer in sorted order.
e.g : The combination [1, 1, 2] and [1, 2, 1] are not unique.

Example 1:
Input : candidates = [2, 1, 2, 7, 6, 1, 5] , target = 8
Output : [ [1, 1, 6] , [1, 2, 5] , [1, 7] , [2, 6] ]
Explanation : The combinations sum up to target are
1 + 1 + 6 => 8.
1 + 2 + 5 => 8.
1 + 7 => 8.
2 + 6 => 8.

Example 2:
Input : candidates = [2, 5, 2, 1, 2] , target = 5
Output : [ [1, 2, 2] , [5] ]
Explanation : The combinations sum up to target are
1 + 2 + 2 => 5.
5 => 5.


Constraints:
1 <= candidates.length <= 100
1 <= candidates[i] <= 50
1 <= target <= 30

MEDIUM
*/

class Solution1
{
    public List<List<Integer>> combinationSum2(int[] candidates, int target) 
    {
        // brute method with recursion
        Arrays.sort(candidates);
        List<Integer> currentSet=new ArrayList<>();
        Set<List<Integer>> powerSet=new HashSet<>();
        generator(candidates,target,currentSet,powerSet,0);
        return new ArrayList<>(powerSet);
    }
    public void generator(int []candidates,int target,List<Integer> currentSet,Set<List<Integer>> powerSet,int index)
    {
        if(index==candidates.length || target<0)
        {
            if(target==0)
            {
                powerSet.add(new ArrayList<>(currentSet));
            }
            return ;
        }
        currentSet.add(candidates[index]);
        generator(candidates,target-candidates[index],currentSet,powerSet,index+1);
        currentSet.remove(currentSet.size()-1);
        generator(candidates,target,currentSet,powerSet,index+1);
    }
}

class Solution2 
{
    public List<List<Integer>> combinationSum2(int[] candidates, int target) 
    {
        // better with recursion
        Arrays.sort(candidates);
        List<Integer> currentSet=new ArrayList<>();
        List<List<Integer>> powerSet=new ArrayList<>();
        generator(candidates,target,currentSet,powerSet,0);
        return powerSet;
    }
    public void generator(int []candidates,int target,List<Integer> currentSet,List<List<Integer>> powerSet,int index)
    {
        // if all the elements are decided whether to pick or not or if the sum has exceeded the target
        if(index==candidates.length || target<=0)
        {
            if(target==0)
            {
                powerSet.add(new ArrayList<>(currentSet));
            }
            return ;
        }
        // picking up a element
        currentSet.add(candidates[index]);
        generator(candidates,target-candidates[index],currentSet,powerSet,index+1);
        // not picking up a element
        currentSet.remove(currentSet.size()-1);
        // skipping those elements who are same with previous elements to avoid duplicates
        while(index<candidates.length-1 && candidates[index]==candidates[index+1])
        {
            index++;
        }
        generator(candidates,target,currentSet,powerSet,index+1);
    }
}

class Solution3
{
    public List<List<Integer>> combinationSum2(int[] candidates, int target) 
    {
        // better with recursion
        Arrays.sort(candidates);
        List<Integer> currentSet=new ArrayList<>();
        List<List<Integer>> powerSet=new ArrayList<>();
        generator(candidates,target,currentSet,powerSet,0);
        return powerSet;
    }
    public void generator(int []candidates,int target,List<Integer> currentSet,List<List<Integer>> powerSet,int index)
    {
        // if all the elements are decided whether to pick or not or if the sum has exceeded the target
        if(index==candidates.length || target<=0)
        {
            if(target==0)
            {
                powerSet.add(new ArrayList<>(currentSet));
            }
            return ;
        }
        // looping for eveery element till the last element for every element
        for(int i=index;i<candidates.length;i++)
        {
            // if the current element is same as the previous element then skip to avoid duplicates 
            if(i>index && candidates[i]==candidates[i-1])
            {
                continue;
            }
            // if the current element itself is greater than the element then the later elements will also be greater 
            if(candidates[i]>target)
            {
                break;
            }
            // picking the element
            currentSet.add(candidates[i]);
            generator(candidates,target-candidates[i],currentSet,powerSet,i+1);
            // remvoing the picked element
            currentSet.remove(currentSet.size()-1);
        }
    }
}