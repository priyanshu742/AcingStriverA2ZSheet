package Recursion.Hard;


/*

Given a string consisting of digits from 2 to 9 (inclusive). Return all possible letter combinations that the number can represent.
Mapping of digits to letters is given in first example.

Example 1:
Input : digits = "34"
Output : [ "dg", "dh", "di", "eg", "eh", "ei", "fg", "fh", "fi" ]
Explanation : The 3 is mapped with "def" and 4 is mapped with "ghi".
So all possible combination by replacing the digits with characters are shown in output.

Example 2:
Input : digits = "3"
Output : [ "d", "e", "f" ]
Explanation : The 3 is mapped with "def".


Constraints:
1 <= digits.length <= 4
digts[i] contains digitd from [2,9].

HARD
*/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution1 
{
    public List<String> letterCombinations(String digits) 
    {
        Map<Integer, String> keypad= new HashMap<>();
        char ch = 'a'; 
        for (int i = 2; i <= 9; i++) 
        {
            int count =3; 
            if(i==7 || i==9)
            {
                count=4;
            }
            StringBuilder letters = new StringBuilder();
            while (count != 0) 
            {
                letters.append(ch);
                ch++;
                count--;
            }
            keypad.put(i, letters.toString());
        }
        StringBuilder str=new StringBuilder();
        List<String> result=new ArrayList<>();
        if(digits.length()==0 || digits=="null")
        {
            return result;
        }
        generator(digits,str,result,keypad,0);
        return result ;
    }
    public void generator(String digits,StringBuilder str,List<String> result,Map<Integer, String> keypad,int index)
    {
        // if digit string is exhausted
        if(index==digits.length())
        {
            result.add(new String(str));
            return;
        }
        int digit=digits.charAt(index)-'0';  // generating the actual digit from String
        String letters=keypad.get(digit); // retrieving letters corresponding the digit
        // running the loop for the entire digits
        for(int i=0;i<letters.length();i++)
        {
            str.append(letters.charAt(i));
            generator(digits,str,result,keypad,index+1);
            str.deleteCharAt(str.length()-1);
        }
    }
}

class Solution2
{
    public List<String> letterCombinations(String digits) 
    {
        Map<Integer, String> keypad= new HashMap<>();
        char ch = 'a'; 
        for (int i = 2; i <= 9; i++) 
        {
            int count =3; 
            if(i==7 || i==9)
            {
                count=4;
            }
            StringBuilder letters = new StringBuilder();
            while (count != 0) 
            {
                letters.append(ch);
                ch++;
                count--;
            }
            keypad.put(i, letters.toString());
        }
        StringBuilder str=new StringBuilder();
        List<String> result=new ArrayList<>();
        if(digits.length()==0 || digits=="null")
        {
            return result;
        }
        generator(digits,str,result,keypad,0,0);
        return result ;
    }
    public void generator(String digits,StringBuilder str,List<String> result,Map<Integer, String> keypad,int index,int letterIndex)
    {
        // if digit string is exhausted
        if(index==digits.length())
        {
            result.add(new String(str));
            return;
        }
        int digit=digits.charAt(index)-'0';
        String letters=keypad.get(digit);
        // if the letters corresponding to the digit is exhausted ;
        if(letterIndex==letters.length())
        {
            return ;
        }
        str.append(letters.charAt(letterIndex)); // picking the letter from the digit
        generator(digits,str,result,keypad,index+1,0); // moving to the next digit of the digits String
        str.deleteCharAt(str.length()-1); // removing that letter
        generator(digits,str,result,keypad,index,letterIndex+1); // moving to the next letter corresponding to that digit
    }
}