
/*

Given a grid of n x m dimension grid of characters board and a string word.
The word can be created by assembling the letters of successively surrounding cells, whether they are next to each other vertically or horizontally. 
It is forbidden to use the same letter cell more than once.
Return true if the word exists in the grid otherwise false.

Example 1:
Input : board = [ ["A", "B", "C", "E"] , ["S" ,"F" ,"C" ,"S"] , ["A", "D", "E", "E"] ] , word = "ABCCED"
https://static.takeuforward.org/content/ProblemSetter-P9Dc3q6C
Output : true
Explanation : The word is coloured in yellow.

Example 2:
Input : board = [["A", "B", "C", "E"] , ["S", "F", "C", "S"] , ["A", "D", "E", "E"]] , word = "SEE"
https://static.takeuforward.org/content/ProblemSetter-Q0bcgifi
Output : true
Explanation : The word is coloured in yellow.


Constraints:
n = board.length
m = board[i].length
1 <= n, m <=6
1 <= word.length <= 15
board and word consist of only lowercase and uppercase English letters.

MEDIUM
*/

class Solution1 
{
    public boolean exist(char[][] board, String word) 
    {
        int row=board.length;
        int column=board[0].length;
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<column;j++)
            {
                if(board[i][j]==word.charAt(0) && check(board,word,row,column,i,j,0))
                {
                    return true;
                }
            }
        }
        return false;
    }
    public boolean check(char[][] board,String word,int row,int column,int i,int j,int index) 
    {
        if(index==word.length())
        {
            return true;
        }
        if(i<0 || j<0 || i>=row || j>=column || board[i][j]=='$')
        {
            return false;
        }
        if(board[i][j]!=word.charAt(index))
        {
            return false;
        }
        char temp=board[i][j]; // actual value
        board[i][j]='$'; // visited
        // searching in all possible directions and storing true if found in any one direction
        boolean result=check(board,word,row,column,i+1,j,index+1) || check(board,word,row,column,i-1,j,index+1) || check(board,word,row,column,i,j+1,index+1) || check(board,word,row,column,i,j-1,index+1);
        board[i][j]=temp; // unvisited
        return result;
    }
}

class Solution2 
{
    public boolean exist(char[][] board, String word) 
    {
        int row=board.length;
        int column=board[0].length;
        int []rowMov={+1,0,0,-1};
        int []colMov={0,-1,+1,0};
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<column;j++)
            {
                // if the first letters is matching then start the search
                if(board[i][j]==word.charAt(0) && check(board,word,i,j,row,column,0,rowMov,colMov))
                {
                    return true;
                }
            }
        }
        return false;
    }
    public boolean check(char[][]board,String word,int i,int j,int row,int column,int index,int []rowMov,int [] colMov)
    {
        // if the word string is exhausted
        if(index==word.length())
        {
            return true;
        }
        // if the index is valid,unvisited
        if(i<0 || j<0 || i>=row || j>=column|| board[i][j]=='$')
        {
            return false;
        }
        // if the index is correct
        if(board[i][j]!=word.charAt(index))
        {
            return false;
        }
        char temp=board[i][j]; // actual value
        board[i][j]='$'; // visited
        // exploring all 4 directions
        for(int ind=0;ind<4;ind++)
        {
            int nextRow=i+rowMov[ind];
            int nextCol=j+colMov[ind];
            if(check(board,word,nextRow,nextCol,row,column,index+1,rowMov,colMov))
            {
                return true;
            }
        }
        board[i][j]=temp; // unvisited
        return false; // if no adjacent index has the required value
    }
}

class Solution3
{
    public boolean exist(char[][] board, String word) 
    {
        int row=board.length;
        int column=board[0].length;
        int []rowMov={+1,0,0,-1};
        int []colMov={0,-1,+1,0};
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<column;j++)
            {
                // if the first letters is matching then start the search
                if(board[i][j]==word.charAt(0) && check(board,word,i,j,row,column,0,rowMov,colMov))
                {
                    return true;
                }
            }
        }
        return false;
    }
    public boolean check(char[][]board,String word,int i,int j,int row,int column,int index,int []rowMov,int [] colMov)
    {
        // if the word string is exhausted
        if(index==word.length())
        {
            return true;
        }
        // if the index is valid,unvisited and correct
        if(i<0 || j<0 || i>=row || j>=column|| board[i][j]=='$' || board[i][j]!=word.charAt(index))
        {
            return false;
        }
        char temp=board[i][j]; // actual value
        board[i][j]='$'; // visited
        // exploring all 4 directions
        for(int ind=0;ind<4;ind++)
        {
            int nextRow=i+rowMov[ind];
            int nextCol=j+colMov[ind];
            if(check(board,word,nextRow,nextCol,row,column,index+1,rowMov,colMov))
            {
                return true;
            }
        }
        board[i][j]=temp; // unvisited
        return false; // if no adjacent index has the required value
    }
}