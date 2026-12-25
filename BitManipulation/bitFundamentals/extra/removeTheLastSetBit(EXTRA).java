package BitManipulation.bitFundamentals.extra;

/* 

Remove the Last Set Bit
Given an integer n, remove the last set bit (the rightmost 1) in its binary representation and return the resulting number.
Can you solve it in O(1) time complexity?

Example 1:
Input: n = 12
Output: 8
Explanation: 12 is 1100 in binary. Removing the rightmost 1 gives 1000, which is 8.

Example 2:
Input: n = 7
Output: 6
Explanation: 7 is 111 in binary. Removing the rightmost 1 gives 110, which is 6.


Constraints:
1 <= n <= 10⁹

EASY
*/

class Solution1
{
    public int removeLastSetBit(int n)
    {
        // brute
        String binary=decimalToBinary(n);  // converts decimal to binary
        for(int j=binary.length()-1;j>=0;j--) // traversing from LSB(right) to MSB(left)
        {
            if(binary.charAt(j)=='1') // catches the rightMost '1' bit
            {
                binary=binary.substring(0,j)+'0'+binary.substring(j+1);  // creates a new substring with '0' at rightMost set bit  
                break;
            }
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
    public int removeLastSetBit(int n)
    {
        n=(n&(n-1));
        return n;
    }
}