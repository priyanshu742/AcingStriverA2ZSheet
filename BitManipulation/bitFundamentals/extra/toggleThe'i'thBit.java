package BitManipulation.bitFundamentals.extra;

/*

Given two integers n and i, toggle the i-th bit of n (counting from the least significant bit, 0-indexed) and return the resulting number. 
A 0 becomes 1, and a 1 becomes 0.
Can you solve it in O(1) time complexity?

Example 1:
Input: n = 5, i = 1
Output: 7
Explanation: 5 is 101 in binary. Toggling bit 1 gives 111, which is 7.

Example 2:
Input: n = 10, i = 3
Output: 2
Explanation: 10 is 1010 in binary. Toggling bit 3 gives 0010, which is 2.


Constraints:
1 <= n <= 10⁹
0 <= i <= 30

EASY
*/

class Solution1
{
    public int toggleIthBit(int n, int i)
    {
        // brute
        String binary=decimalToBinary(n);  // converts decimal to binary
        for(int j=binary.length()-1;j>=0;j--) // traversing from LSB(right) to MSB(left)
        {
            if(i==0)  // finds the appropriate position
            {
                if(binary.charAt(j)=='0') // if the 'i'th bit is 0 
                {
                    binary=binary.substring(0,j)+'1'+binary.substring(j+1);  // creates a new substring with '1' at 'i'th position
                }
                else // if the 'i'th bit is 1
                {
                    binary=binary.substring(0,j)+'0'+binary.substring(j+1);  // creates a new substring with '0' at 'i'th position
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
    public int toggleIthBit(int n, int i)
    {
        n=(n ^ (1<<i));
        return n;
    }
}