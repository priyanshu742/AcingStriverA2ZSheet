package BitManipulation.bitFundamentals;

/*

Given a non-negative integer n, determine whether it is odd.
Return true if the number is odd, otherwise return false.
A number is odd if it is not divisible by 2 (i.e., n % 2 != 0).

Example 1:
Input: n = 7
Output: true
Explanation: 7 is not divisible by 2. Hence, it is odd.

Example 2:
Input: n = 0
Output: false
Explanation: 0 is divisible by 2. Hence, it is not odd.


Constraints:
0 <= n <= 104

EASY
*/

class Solution1
{
    public boolean isOdd(int n) 
    {
        // normal
        if(n%2!=0)
        {
            return  true;
        }
        return false;
    }
}

class Solution2
{
    public boolean isOdd(int n) 
    {
        // brute
        String binary=decimalToBinary(n);  // converts decimal to binary
        int len=binary.length();  // length of string
        if(binary.charAt(len-1)=='1') // checking if the the LSB(rightmost bit) is '1' or not
        {
            return true;
        }
        return false;
    }
    public String decimalToBinary(int n) // converts decimal to binary
    {
        StringBuilder res= new StringBuilder();  // stores the binary representation
        while(n!=0)
        {
            if(n%2!=0) // if the remainder is 1
            {
                res.append('1');
            }
            else // if the remainder is 0
            {
                res.append('0');
            }
            n=n/2; // dividing by 2
        }
        while(res.length()<31) // pad with leading zeroes upto 31 bits
        {
            res.append('0');
        }
        res.reverse(); // reversing the obtained string
        return res.toString(); // converting back to string
    }
}

class Solution3 
{
    public boolean isOdd(int n) 
    {
        // optimal
        if((n & 1)==1)
        {
            return true;
        }
        return false;
    }
}