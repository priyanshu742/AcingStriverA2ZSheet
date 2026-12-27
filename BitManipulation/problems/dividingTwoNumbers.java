package BitManipulation.problems;

/*

Given the two integers, dividend and divisor. Divide without using the mod, division, or multiplication operators and return the quotient.
The fractional portion of the integer division should be lost as it truncates toward zero.
As an illustration, 8.345 and -2.7335 would be reduced to 8 and -2 respectively.

Note: Assume we are dealing with an environment that could only store integers within the 32-bit signed integer range: [−231, 231 − 1]. 
For this problem, if the quotient is strictly greater than 231 - 1, then return 231 - 1, 
and if the quotient is strictly less than -231, then return -231.

Example 1:
Input : Dividend = 10 , Divisor = 3
Output : 3
Explanation : 10/3 = 3.33 , truncated to 3.

Example 2:
Input : Dividend = 7 , Divisor = -3
Output : -2
Explanation : 7/-3 = -2.33 , truncated to -2.


Constraints:
-231 <= dividend , divisor <= 231 - 1
divisor != 0

MEDIUM
*/

class Solution1
{
    public int divide(int dividend, int divisor) 
    {
        // brute
        if(dividend==divisor) // if both are equal
        {
            return 1;
        }
        long quotient=0; // stores the division result
        long sum=0; // stores the sum
        boolean isNegative=false; // stores the sign(false=positive)
        if(dividend>=0 && divisor<0)  // n/-d
        {
            isNegative=true; // (true=negative)
        }
        if(dividend<0 && divisor>0) // -n/d
        {
            isNegative=true; // (true=negative)
        }
        long divd=Math.abs((long)dividend); // new positive dividend 
        long divs=Math.abs((long)divisor); // new positive divisor
        while(sum+divs<=divd) // works until the sum is less than or equal to dividend
        {
            quotient++;
            sum=sum+divs; // adds divisor to sum
        }
        if(quotient>=(1L<<31) && isNegative==true) // exact Integer MIN_VALUE
        {
            return Integer.MIN_VALUE;
        }
        else if(quotient>=(1L<<31) && isNegative==false) // Integer overflow
        {
            return Integer.MAX_VALUE;
        }
        else if(isNegative==true) // negative quotient
        {
            return -(int)quotient;
        }
        return (int)quotient; // positive quotient
    }
}

class Solution2
{
    public int divide(int dividend, int divisor) 
    {
        // optimal
        if(divisor==dividend) // if both are equal
        { 
            return 1;
        }
        boolean isNegative=false;  // stores the sign(false=positive)
        if(dividend>=0 && divisor<0)  // n/-d
        {
            isNegative=true; // (true=negative)
        }
        if(dividend<0 && divisor>0) // -n/d
        {
            isNegative=true; // (true=negative)
        }
        long divd=Math.abs((long)dividend); // new positive dividend 
        long divs=Math.abs((long)divisor);  // new positive divisor
        long quotient=0; // stores the division result
        while(divd>=divs) // while the dividend is greater than or equal to divisor
        {
            int pow2=0; // stores the powerof2
            while(divd>=(divs<<pow2+1)) // finds the largest powerOf2 such that (divs * 2^pow2)<=divd)
            {
                pow2++; // increasing the powerof2
            }
            quotient=quotient+(1L<<pow2); // adds 2^pow2 to quotient
            divd=divd-(divs<<pow2); // subtracts (divs * 2^pow2) from dividend
        }
        if(quotient>=(1L<<31) && isNegative==true) // exact Integer MIN_VALUE
        {
            return Integer.MIN_VALUE;
        }
        else if(quotient>=(1L<<31) && isNegative==false) // Integer overflow
        { 
            return Integer.MAX_VALUE;
        }
        else if(isNegative==true) // negative quotient
        {
            return -(int)quotient;
        }
        return (int)quotient;  // positive quotient
    }
}