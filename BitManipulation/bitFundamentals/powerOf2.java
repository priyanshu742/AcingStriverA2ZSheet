package BitManipulation.bitFundamentals;

/*

Given an integer n, return true if it is a power of two. Otherwise, return false.
An integer n is a power of two if there exists an integer x such that n == 2x.
You must solve it without using loops or recursion.

Example 1:
Input: n = 1
Output: true
Explanation: 20 = 1

Example 2:
Input: n = 16
Output: true
Explanation: 24 = 16


Constraints:
-231 <= n <= 231 - 1

EASY
*/

class Solution3
{
    public boolean isPowerOfTwo(int n) 
    {
        // brute
        if(n<=0) // if the number is 0 or less than 0
        {
            return false;
        }
        int count=0; // counts the number of set bits
        String binary=decimalToBinary(n); // converts decimal to binary
        for(int i=binary.length()-1;i>=0;i--) // traversing from LSB(right) to MSB(left)
        {
            if(binary.charAt(i)=='1') // if the bit is 1
            {
                count++;
            }
        }
        if(count==1) // if the number of set bits is 1
        {
            return true;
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
    public boolean isPowerOfTwo(int n) 
    {
        // optimal
        if(n<=0)  // if the number is 0 or less than 0
        {
            return false;
        }
        if((n&n-1) ==0) // if the no. is power of 2
        {
            return true;
        }
        return false;
       
    }
}