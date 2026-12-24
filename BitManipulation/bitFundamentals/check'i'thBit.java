
/*

Given two integers n and i, 
return true if the ith bit in the binary representation of n (counting from the least significant bit, 0-indexed) is set (i.e., equal to 1). 
Otherwise, return false.

Example 1:
Input: n = 5, i = 0
Output: true
Explanation: Binary representation of 5 is 101. The 0-th bit from LSB is set (1).

Example 2:
Input: n = 10, i = 1
Output: true
Explanation: Binary representation of 10 is 1010. The 1-st bit from LSB is set (1).


Constraints:
1 <= n <= 109
0 <= i <= 31

EASY
*/

class Solution1
{
    public boolean checkIthBit(int n, int i) 
    {
        // brute 
       String binary=decimalToBinary(n); // converts decimal to binary
       for(int j=binary.length()-1;j>=0;j--) // traversing from LSB(right) to MSB(left)
       {
            if(i==0) // finds the appropriate position
            {
                if(binary.charAt(j)=='1') // if the 'i'th bit is 1
                {
                    return true;
                }
                else   // if the 'i'th bit is 0
                {
                    return false;
                }
            }
            i--;
       }
       return false;
    }
    public String decimalToBinary(int n) // converts decimal to binary
    {
        StringBuilder res=new StringBuilder(); // stores the binary representation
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

class Solution2 
{
    public boolean checkIthBit(int n, int i) 
    {
        // optimal 
        // using leftShift Operator
        // leftShifts 1 (i times) and ands with n
        if((n & (1<<i))!=0)  // if the 'i'th bit is 1
        {
            return true; 
        }
        return false;  // if the 'i'th bit is 0
    }
}

class Solution3 
{
    public boolean checkIthBit(int n, int i) 
    {
        // optimal 
        // using rightShift Operator
        // pushes the 'i'th bit to LSB and & with 1
        if((1 & (n>>i))==1) // if the 'i'th bit is 1
        {
            return true;
        }
        return false;  // if the 'i'th bit is 0
    }
}