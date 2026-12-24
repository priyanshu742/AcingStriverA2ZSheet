package BitManipulation.bitFundamentals;
/*

Given an integer n, return the number of set bits (1s) in its binary representation.
Can you solve it in O(log n) time complexity?

Example 1:
Input: n = 5
Output: 2
Explanation: The binary representation of 5 is 101, which has 2 set bits.

Example 2:
Input: n = 15
Output: 4
Explanation: The binary representation of 15 is 1111, which has 4 set bits.


Constraints:
0 ≤ n ≤ 10⁹

EASY
*/

class Solution1 
{
    public int countSetBits(int n) 
    {
        // brute
        int count=0; // Counts the Number of Set Bits
        String binary=decimalToBinary(n); // converts decimal to binary
        for(int i=binary.length()-1;i>=0;i--) //traversing from LSB(right) to MSB(left)
        {
            if(binary.charAt(i)=='1') // if the bit is 1
            {
                count++;
            }
        }
        return count;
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

class Solution2 
{
    public int countSetBits(int n) 
    {
        // better
        int count=0; // Counts the Number of Set Bits
        while(n!=0) 
        {
            if(n%2!=0) // if the remainder is 1 then the bit will be 1
            {
                count++;
            }
            n=n/2; // dividing by 2
        }
        return count;
    }
}

class Solution3
{
    public int countSetBits(int n) 
    {
        // optimal
        int count=0; // Counts the Number of Set Bits
        // while(n>0) // works only for positive integers
        while(n!=0) // works until all the set bits are turned off
        {
            n=n&n-1; 
            count++; 
        }
        return count;
        
    }
}