package Recursion.implementationProblems;

/*

A digit string is considered good if the digits at even indices (0-based) are even digits (0, 2, 4, 6, 8) and the digits at odd indices are prime digits (2, 3, 5, 7).
Given an integer n, return the total number of good digit strings of length n. As the result may be large, return it modulo 109 + 7.
A digit string is a string consisting only of the digits '0' through '9'. It may contain leading zeros.

Example 1:
Input: n = 1
Output: 5
Explanation:
Only one index (0) → must be even.
Valid strings: "0", "2", "4", "6", "8"

Example 2:
Input: n = 2
Output: 20
Explanation:
Index 0: 5 options (even digits)
Index 1: 4 options (prime digits)
Total: 5 * 4 = 20


Constraints:
1 <= n <= 1015

EASY
*/

/* LEETCODE description

A digit string is good if the digits (0-indexed) at even indices are even and the digits at odd indices are prime (2, 3, 5, or 7).

For example, "2582" is good because the digits (2 and 8) at even positions are even and the digits (5 and 2) at odd positions are prime. 
However, "3245" is not good because 3 is at an even index but is not even.
Given an integer n, return the total number of good digit strings of length n. Since the answer may be large, return it modulo 109 + 7.
A digit string is a string consisting of digits 0 through 9 that may contain leading zeros.

Example 1:
Input: n = 1
Output: 5
Explanation: The good numbers of length 1 are "0", "2", "4", "6", "8".

Example 2:
Input: n = 4
Output: 400

Example 3:
Input: n = 50
Output: 564908303

*/

class Solution
{
    public int countGoodNumbers(long n) 
    {
        // Your code goes here
        long mod=(long)1e9+7;
        long even=(n+2-1)/2; // even indices
        long odd=n/2; // odd indices
        return (int)((pow(5,even,1,mod) * pow(4,odd,1,mod))%mod);
    }
    public long pow(long base,long exp,long ans,long mod)
    {
        if(exp==0)
        {
            return ans;
        }
        // if exp is odd
        if(exp%2==1)
        {
            ans=(ans*base)%mod;
        }
        // if exp is even
        base=(base*base)%mod ;
        return pow(base,exp/2,ans,mod);
    }
}