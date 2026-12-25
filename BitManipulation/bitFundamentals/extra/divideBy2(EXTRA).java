package BitManipulation.bitFundamentals.extra;

/* 

Given a non-negative integer n, return the result of dividing it by 2, discarding any remainder.
Can you solve it without using the / operator?

Example 1:
Input: n = 12
Output: 6
Explanation: 12 is 1100 in binary. Shifting right by 1 gives 110, which is 6.

Example 2:
Input: n = 7
Output: 3
Explanation: 7 is 111 in binary. Shifting right by 1 gives 11, which is 3.


Constraints:
0 <= n <= 10⁹

EASY
*/

class Solution1
{
    public int divideByTwo(int n)
    {
        // better
        n=n/2; 
        return n;
    }
}

class Solution2
{
    public int divideByTwo(int n)
    {
        // brute
        String binary=decimalToBinary(n);  // converts decimal to binary
        binary=binary.substring(0,binary.length()-1); // drops the rightMost bit (LSB)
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

class Solution3
{
    public int divideByTwo(int n)
    {
        // optimal
        n=n>>1; // divides by 2(rightShifts by 1 bit)
        return n;
    }
}