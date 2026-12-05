import java.util.ArrayList;
import java.util.List;

/*

Given a string num consisting of only digits and an integer target.
Return all possibilities to insert the binary operators '+' , '*' , '-' between the digits of string nums, such that resultant expression evaluates to target value.
Note that operands in returned expression should not contain leading zeros.
Note that the given number can consist of multiple digits.

Example 1:
Input : num = "123", target = 6
Output : ["1*2*3" , "1+2+3"]
Explanation :
Both "1*2*3" and "1+2+3" evaluate to 6.

Example 2:
Input : num = "0232", target = 8
Output : ["0+2*3+2" , "0+2+3*2"]
Explanation :
Both "0+2*3+2" and "0+2+3*2" evaluate to 8


Constraints:
1<= num.length <= 10
num consist of only digits
-231 <= target <= 231 - 1

HARD
*/

class Solution 
{
    public List<String> addOperators(String s, int target) 
    {
        StringBuilder str=new StringBuilder();
        List<String> result=new ArrayList<>();
        generate(s,target,str,result,0,0,0);
        return result;
    }
    public void generate(String s,int target,StringBuilder str,List<String> result,int index,long eval,long prev)
    {
        // if all the digits of s have been used
        if(index==s.length())
        {
            if(eval==target) // if the value evaluated is equal to target 
            {
                result.add(new String(str));
            }
            return ;
        }
        long num=0; 
        int len=str.length(); // current length
        // exploring all the possible combinations
        for(int i=index;i<s.length();i++)
        {   
            // handles 0
            if(i>index && s.charAt(index)=='0') // if the character is '0' and it is not the first indexex
            {
                return ;
            }
            num=num*10+(s.charAt(i)-'0'); // extracting the numeric value of the current string
            if(index==0)  // if it is the first characater in the string
            {
                str.append(num); // adding only the number without any operand
                generate(s,target,str,result,i+1,num,num);
                str.setLength(len);  // trimming to the original length
            }
            else
            {
                // adding the '+' operator
                str.append("+").append(num);
                generate(s,target,str,result,i+1,eval+num,num);
                str.setLength(len);  // trimming to the original length

                // adding the '-' operator
                str.append('-').append(num);
                generate(s,target,str,result,i+1,eval-num,-num);
                str.setLength(len); // trimming to the original length

                // adding the '*' operator
                str.append("*").append(num);
                generate(s,target,str,result,i+1,eval-prev+(prev*num),prev*num); // handling the precedence of the '*' operator
                str.setLength(len);  // trimming to the original length
            }
        }
    }
}