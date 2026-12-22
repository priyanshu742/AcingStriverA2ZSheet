package BitManipulation.bitFundamentals;

/*

Given two integers a and b, swap them in-place using only 2 variables (without using a temporary variable).
Can you solve it using:
Arithmetic operations?
Bitwise XOR?

Example 1:
Input: a = 5, b = 10
Output: a = 10, b = 5

Example 2:
Input: a = -100, b = -200
Output: a = -200, b = -100


Constraints:
109 <= a, b <= 109

EASY
*/

class Solution1 
{
    /**
     * Swaps two integers and returns them as an array.
     *
     * @param a the first integer
     * @param b the second integer
     * @return an array with the two integers swapped
     */
    public int[] swap(int a, int b) 
    {
        // optimal using xor operator
        a=a^b;
        b=a^b; // b=(a^b)^b =a
        a=a^b; // a=(a^b)^b(a) =b
        return new int[]{a,b};
    }
}

class Solution2
{
    /**
     * Swaps two integers and returns them as an array.
     *
     * @param a the first integer
     * @param b the second integer
     * @return an array with the two integers swapped
     */
    public int[] swap(int a, int b) 
    {
        // using a third variable
        int temp=a;
        a=b;
        b=temp;
        return new int[]{a,b};
    }
}

class Solution3
{
    /**
     * Swaps two integers and returns them as an array.
     *
     * @param a the first integer
     * @param b the second integer
     * @return an array with the two integers swapped
     */
    public int[] swap(int a, int b) 
    {
        // using arithmetic operators
        a=a+b;
        b=a-b; // b=(a+b)-b=a
        a=a-b; // a=(a+b)-b(a)=b 
        return new int[]{a,b};
    }
}
