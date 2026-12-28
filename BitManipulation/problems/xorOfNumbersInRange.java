package BitManipulation.problems;

/*

Given two integers L and R. Find the XOR of the elements in the range [L , R].

Example 1:
Input : L = 3 , R = 5
Output : 2
Explanation : answer = (3 ^ 4 ^ 5) = 2.

Example 2:
Input : L = 1, R = 3
Output : 0
Explanation : answer = (1 ^ 2 ^ 3) = 0.


Constraints:
1 <= L <= R <= 109

*/

class Solution1
{
    public int findRangeXOR(int l, int r) 
    {
        // brute
        int xor=0;
        for(int i=l;i<=r;i++)
        {
            xor=xor^i;
        }
        return xor;
    }
}

class Solution2 
{
    public int findRangeXOR(int l, int r) 
    {
        /// xor of l to r
        // optimal
        return xor1toN(l-1)^xor1toN(r); // xor of [1..l-1] cancels out common prefix in [1...r], leaving xor of [l...r]
    }
    public int xor1toN(int N) // calculates xor of all numbers from 1 to N
    {
        /// xor of 1 to N
        // optimal
        if(N%4==1)
        {
            return 1; // pattern repeats every 4 numbers : remainder 1 -> 1
        }
        else if(N%4==2)
        {
            return N+1; // remainder 2 -> N+1
        }
        else if(N%4==3)
        {
            return 0; // remainder 3 -> 0
        }
        else if(N%4==0)
        {
            return N; // remainder 0 ->N (also handles N=0 when l=1)
        }
        return -1;// fallBack for compiler
    }
}