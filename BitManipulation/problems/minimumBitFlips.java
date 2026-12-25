package BitManipulation.problems;

/*

Given two integers start and goal. Flip the minimum number of bits of start integer to convert it into goal integer.
A bits flip in the number val is to choose any bit in binary representation of val and flipping it from either 0 to 1 or 1 to 0.

Example 1:
Input : start = 10 , goal = 7
Output : 3
Explanation : The binary representation of 10 is "1010".
The binary representation of 7 is "111".
If we flip the underlined bits in binary representation of 10 then we will obtain our goal.

Example 2:
Input : start = 3 , goal = 4
Output : 3
Explanation : The binary representation of 3 is "011".
The binary representation of 4 is "100".
So if we flip all the three bits of 3 then we will reach our goal number.


Constraints:
1 <= start , end <= 109

EASY
*/

class Solution1
{
    public int minBitsFlip(int start, int goal) 
    {
        // brute
        int count=0;  // Counts the Number of minimum flipped Bits
        String binaryStart=decimalToBinary(start); // converts decimal to binary
        String binaryGoal=decimalToBinary(goal); // converts decimal to binary
        for(int i=binaryStart.length()-1;i>=0;i--) //traversing from LSB(right) to MSB(left)
        {
            if(binaryStart.charAt(i)!=binaryGoal.charAt(i)) // checks if the bits are different ar 'i'th position
            {
                count++;
            }
        }
        return count;
    }
    public String decimalToBinary(int n)  // converts decimal to binary
    {
        StringBuilder res=new StringBuilder();  // stores the binary representation
        while(n!=0) 
        {
            if(n%2!=0)  // if the remainder is 1
            {
                res.append('1');
            }
            else // if the remainder is 0
            {
                res.append('0');
            }
            n=n/2;  // dividing by 2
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
    public int minBitsFlip(int start, int goal) 
    {
        // optimal
        int count=0; // counts the minimum number of flipped bits
        int ans=start^goal; // contains bit '1' at positions  where start and goal differ
        while(ans!=0) // counting the no. of 1's in ans
        {
            ans=ans&(ans-1); // unsets the rightmost set bit
            count++;
        }
        return count;
    }
}

class Solution3 
{
    public int minBitsFlip(int start, int goal) 
    {
        // optimal
        int count=0; // counts the minimum number of flipped bits
        int ans=start^goal; // contains bit '1' at positions  where start and goal differ
        while(ans!=0) // counting the no. of 1's in ans
        {
            if(ans%2!=0) // if the remainder is 1 then the bit will be 1
            {
                count++;
            }
            ans=ans/2; // dividing by 2
        }
        return count;
    }
}