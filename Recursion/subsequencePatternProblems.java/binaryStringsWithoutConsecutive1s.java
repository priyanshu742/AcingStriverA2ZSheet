
import java.util.ArrayList;
import java.util.List;

/*

Given an integer n, return all binary strings of length n that do not contain consecutive 1s. Return the result in lexicographically increasing order.
A binary string is a string consisting only of characters '0' and '1'.

Example 1:
Input: n = 3
Output: ["000", "001", "010", "100", "101"]
Explanation: All strings are of length 3 and do not contain consecutive 1s.

Example 2:
Input: n = 2
Output: ["00", "01", "10"]


Constraints:
1 <= n <= 20

HARD
*/

class Solution 
{
    public List<String> generateBinaryStrings(int n) 
    {
        StringBuilder str=new StringBuilder();
        List<String> result=new ArrayList<>();
        generate(n,0,str,result);
        return result;
    }
    public void generate(int n,int index,StringBuilder str,List<String> result)
    {
        if(index==n)
        {
            result.add(new String(str));
            return ;
        }
        // lexographical order is required thats why this step is first otherwise if statement can be placed first
        str.append('0');
        generate(n,index+1,str,result);
        str.deleteCharAt(str.length()-1);
        // if the string is empty or the previous element is 0 then insert 1
        if(str.length()==0 || str.charAt(str.length()-1)!='1')
        {
            str.append('1');
            generate(n,index+1,str,result);
            str.deleteCharAt(str.length()-1);
        }
    }
}