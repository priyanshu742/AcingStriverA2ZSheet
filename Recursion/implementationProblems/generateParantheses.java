package Recursion.implementationProblems;

import java.util.ArrayList;
import java.util.List;

/*

Given an integer n.Generate all possible combinations of well-formed parentheses of length 2 x N.

Example 1:
Input : n = 3
Output : [ "((()))" , "(()())" , "(())()" , "()(())" , "()()()" ]

Example 2:
Input : 2
Output : [ "(())" , "()()" ]


Constraints:
1 <= n <= 8

EASY
*/

class Solution 
{
    public List<String> generateParenthesis(int n) 
    {
        List<String> result=new ArrayList<>();
        StringBuilder str=new StringBuilder();
        generateAllCombinations(n,0,0,str,result);
        return result;
    }
    public void generateAllCombinations(int n,int openN,int closedN,StringBuilder str,List<String> result)
    {
        if(openN==n && closedN==n)
        {
            result.add(new String(str));
            return ;
        }
        if(openN<n)
        {
            str.append('(');
            generateAllCombinations(n,openN+1,closedN,str,result);
            str.deleteCharAt(str.length()-1);
        }
        if(closedN<openN)
        {
            str.append(')');
            generateAllCombinations(n,openN,closedN+1,str,result);
            str.deleteCharAt(str.length()-1);
        }
    }
}