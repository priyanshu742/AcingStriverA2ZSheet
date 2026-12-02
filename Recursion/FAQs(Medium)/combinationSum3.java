import java.util.ArrayList;
import java.util.List;

/*

Determine all possible set of k numbers that can be added together to equal n while meeting the following requirements:
There is only use of numerals 1 through 9.
A single use is made of each number.
Return list of every feasible combination that is allowed. 
The combinations can be returned in any order, but the list cannot have the same combination twice.

Example 1:
Input : k = 3 , n = 7
Output : [ [1, 2, 4] ]
Explanation :
1 + 2 + 4 = 7
There are no other valid combinations.

Example 2:
Input : k = 3, n = 9
Output : [[1, 2, 6],[1, 3, 5],[2, 3, 4]]
Explanation :
1 + 2 + 6 = 9
1 + 3 + 5 = 9
2 + 3 + 4 = 9
There are no other valid combinations.


Constraints:
2 <= k <= 9
1 <= n <= 60

MEDIUM
*/
class Solution 
{
    public List<List<Integer>> combinationSum3(int k, int n) 
    {
        List<Integer> currentSet=new ArrayList<>();
        List<List<Integer>> powerSet=new ArrayList<>();
        generator(k,n,currentSet,powerSet,1);
        return powerSet;
    }
    public void generator(int k,int n,List<Integer> currentSet,List<List<Integer>> powerSet,int num)
    {
        // if size===k 
        if(currentSet.size()==k)
        {
            // if sum is equal to n
            if(n==0)
            {
                powerSet.add(new ArrayList<>(currentSet));
            }
            return ;
        }
        if(num>9 || n<num)
        {
            return ;
        }
        // pick 
        currentSet.add(num);
        generator(k,n-num,currentSet,powerSet,num+1);
        currentSet.remove(currentSet.size()-1);
        // not pick
        generator(k,n,currentSet,powerSet,num+1);
    }
}
