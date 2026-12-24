package BitManipulation.bitFundamentals;

/*

You are given a positive integer n.
Your task is to set the rightmost unset bit (0 bit) in the binary representation of n.
Setting a bit means changing it from 0 to 1. Return the resulting integer after performing the operation.

Example 1:
Input: n = 10
Output: 11
Explanation: 10 is 1010 in binary. The rightmost 0 bit is set to 1, producing 1011, which is 11.

Example 2:
Input: n = 13
Output: 15
Explanation: 13 is 1101. Its rightmost unset bit is changed to 1: 1101 -> 1111. Therefore, the result is 15.


Constraints:
1 <= n <= 109

EASY
*/
class Solution1 
{
    public int setRightmostUnsetBit(int n) 
    {
        // brute
        String binary=decimalToBinary(n);  // converts decimal to binary
        for(int j=binary.length()-1;j>=0;j--) // traversing from LSB(right) to MSB(left)
        {
            if(binary.charAt(j)=='0') // catches the rightMost '0' bit 
            {
                binary=binary.substring(0,j)+'1'+binary.substring(j+1); // creates a new substring with '1' at rightMost unset bit  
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
    public int setRightmostUnsetBit(int n) 
    {
        // optimal
        n=(n | (n+1));
        return n;
    }
}