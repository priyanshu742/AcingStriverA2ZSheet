package BitManipulation.bitFundamentals.extra;
/*

Set the i-th Bit

Given two integers n and i, set the i-th bit of n (counting from the least significant bit, 0-indexed) to 1 and return the resulting number. 
If the bit is already 1, n stays the same.
Can you solve it in O(1) time complexity?

Example 1:
Input: n = 10, i = 2
Output: 14
Explanation: 10 is 1010 in binary. Setting bit 2 gives 1110, which is 14.

Example 2:
Input: n = 7, i = 0
Output: 7
Explanation: 7 is 111 in binary. Bit 0 is already set, so the number doesn't change.


Constraints:
1 <= n <= 10⁹
0 <= i <= 30

EASY
*/

class Solution1
{
    public int setIthBit(int n, int i)
    {
        // brute
        String binary=decimalToBinary(n); // converts decimal to binary
        for(int j=binary.length()-1;j>=0;j--) // traversing from LSB(right) to MSB(left)
        {
            if(i==0) // finds the appropriate position
            {
                if(binary.charAt(j)=='0') // if the 'i'th bit is 0 
                {
                    binary=binary.substring(0,j)+'1'+binary.substring(j+1); // creates a new substring with '1' at 'i'th position
                }
            }
            i--;
        }
        int newNum=binaryToDecimal(binary); // converts binary to decimal
        return newNum;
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
    public int binaryToDecimal(String binary) // converts binaryToDecimal
    {
        int num=0; // stores the decimal representation 
        int p2=1; // power of 2
        for(int i=binary.length()-1;i>=0;i--) // traversing from LSB(right) to MSB(left)
        {
            if(binary.charAt(i)=='1') // if the bit is 1
            {
                num=num+p2; // adding the power of 2 to the decimal representation
            }
            p2=p2*2; // multiplying by 2
        }
        return num;
    }
}

class Solution2
{
    public int setIthBit(int n, int i)
    {
        // optimal
        n=(n | (1<<i));
        return n;
    }
}