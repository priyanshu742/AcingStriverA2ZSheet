
import java.util.ArrayList;
import java.util.List;

/*

Given a string s partition string s such that every substring of partition is palindrome. Return all possible palindrome partition of string s.

Example 1:
Input : s = "aabaa"
Output : [ [ "a", "a", "b", "a", "a"] , [ "a", "a", "b", "aa"] , [ "a", "aba", "a"] , [ "aa", "b", "a", "a"] , [ "aa", "b", "aa" ] , [ "aabaa" ] ]
Explanation : Above all are the possible ways in which the string can be partitioned so that each substring is a palindrome.

Example 2:
Input : s = "baa"
Output : [ [ "b", "a", "a"] , [ "b", "aa" ] ]
Explanation : Above all are the possible ways in which the string can be partitioned so that each substring is a palindrome.


Constraints:
1<= s.length <= 16
s contains only lowercase English letters.

HARD
*/

class Solution1 
{
    public List<List<String>> partition(String s) 
    {
        List<String> currentSet=new ArrayList<>();
        List<List<String>> powerSet=new ArrayList<>();
        generator(s,currentSet,powerSet,0);
        return powerSet;
    }
    public void generator(String s,List<String> currentSet,List<List<String>> powerSet,int index)
    {
        // reached the end of the string
        if(index==s.length())
        {
            powerSet.add(new ArrayList<>(currentSet));
            return ;
        }
        for(int i=index;i<s.length();i++)
        {
            // only cut if (index,i) is a Palindrome
            if(isPalindrome(s,index,i))
            {
                currentSet.add(s.substring(index,i+1));
                generator(s,currentSet,powerSet,i+1);
                currentSet.remove(currentSet.size()-1);
            }
        }
    }
    public boolean isPalindrome(String str,int start,int end)
    {
        while(start<=end)
        {
            if(str.charAt(start)!=str.charAt(end))
            {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}

class Solution2 
{
    public List<List<String>> partition(String s) 
    {
        List<String> currentSet=new ArrayList<>();
        List<List<String>> powerSet=new ArrayList<>();
        generator(s,currentSet,powerSet,0,0);
        return powerSet;
    }
    public void generator(String s,List<String> currentSet,List<List<String>> powerSet,int start,int end)
    {
        // reached the end of the string
        if(end==s.length())
        {
            // only add if the characters are cleanly partitioned (start caught up to end)
            if(start==s.length())
            {
                powerSet.add(new ArrayList<>(currentSet));
            }
            return ;
        }
        // only cut if (start,end) is a Palindrome
        if(isPalindrome(s,start,end))
        {
            currentSet.add(s.substring(start,end+1));
            generator(s,currentSet,powerSet,end+1,end+1); // start from substring
            currentSet.remove(currentSet.size()-1);
        }
        // not pick
        generator(s,currentSet,powerSet,start,end+1); 
    }
    public boolean isPalindrome(String str,int start,int end)
    {
        while(start<=end)
        {
            if(str.charAt(start)!=str.charAt(end))
            {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}