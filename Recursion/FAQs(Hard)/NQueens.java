import java.util.ArrayList;
import java.util.List;

/*

The challenge of arranging n queens on a n × n chessboard so that no two queens attack one another is known as the "n-queens puzzle."

Return every unique solution to the n-queens puzzle given an integer n. The answer can be returned in any sequence.

Every solution has a unique board arrangement for the placement of the n-queens, where 'Q' and '.' stand for a queen and an empty space, respectively.

Here are the attack rules for N-Queens:
Same Row - No two queens can be in the same row.
Same Column - No two queens can be in the same column.
Same Diagonal (top-left to bottom-right) - No two queens can share the same diagonal where (row - col) is equal.
Same Anti-Diagonal (top-right to bottom-left) - No two queens can share the same anti-diagonal where (row + col) is equal.

Example 1:
Input : n = 4
Output : [[".Q.." , "...Q" , "Q..." , "..Q."] , ["..Q." , "Q..." , "...Q" , ".Q.."]]
Explanation : There are two possible combinations as shown below.
https://static.takeuforward.org/content/1789481625_5Yugvbee.webp


Example 2:
Input : n = 2
Output : [ [] ]
Explanation : There is no possible combination for placing two queens on a board of size 2*2.


Constraints:
1 <= n <= 9

HARD
*/

class Solution1 
{
    public List<List<String>> solveNQueens(int n) 
    {
        // optimal recursion with hashing
        // recursion traverses column(left to right) and for loop traverses row(top to bottom);
        List<List<String>> result=new ArrayList<>();
        // creating a chess board and marking
        char[][]board=new char[n][n];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                board[i][j]='.';
            }
        }
        // hash arrays to mark the covered rows and diagonals
        int leftRow[]=new int[n];
        int upperDiagonal[]=new int[2*n-1];
        int lowerDiagonal[]=new int[2*n-1];
        place(n,board,leftRow,upperDiagonal,lowerDiagonal,result,0);
        return result;
    }
    public void place(int n,char[][] board,int []leftRow,int upperDiagonal[],int lowerDiagonal[],List<List<String>> result,int col)
    {
        // if all the columns are succesfully filled
        if(col==n)
        {
            List<String> temp=new ArrayList<>();
            // traverses row one by one from top to bottom
            for(int row=0;row<n;row++)
            {
                temp.add(new String(board[row])); // copying the entire row into the list
            }
            result.add(temp);
            return ;
        }
        // traverses row from top to bottom
        for(int row=0;row<n;row++)
        {
            if(leftRow[row]==0 && upperDiagonal[row+col]==0 && lowerDiagonal[n-1+row-col]==0) // checks if the placement is valid
            {
                // marking
                board[row][col]='Q';
                leftRow[row]=1;
                upperDiagonal[row+col]=1;
                lowerDiagonal[n-1+row-col]=1;
                // traverses columns from left to right
                place(n,board,leftRow,upperDiagonal,lowerDiagonal,result,col+1);
                // unmarking and backtracking
                board[row][col]='.';
                leftRow[row]=0;
                upperDiagonal[row+col]=0;
                lowerDiagonal[n-1+row-col]=0;
            }
        }
    }
}

class Solution2 
{
    public List<List<String>> solveNQueens(int n) 
    {
        // recursion with hashing
        // recursion traverses column(left to right) and for loop traverses row(top to bottom);
        List<List<String>> result=new ArrayList<>();
        // creating a chess board and marking
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                board[i][j]='.';
            }
        }
        // hash arrays to mark the covered rows and diagonals
        int leftRow[]=new int[n];
        int upperDiagonal[]=new int[2*n-1];
        int lowerDiagonal[]=new int[2*n-1];
        place(n,board,result,leftRow,upperDiagonal,lowerDiagonal,0);
        return result;
    }
    public void place(int n,char[][] board,List<List<String>> result,int leftRow[],int upperDiagonal[],int lowerDiagonal[],int col)
    {
        // if all the columns are succesfully filled
        if(col==n)
        {
            List<String> temp=new ArrayList<>();
            // traverses row one by one from top to bottom
            for(int row=0;row<n;row++)
            {
                // string to add the row Entries
                StringBuilder rowStr=new StringBuilder();
                // traverses column one by one from left to right
                for(int column=0;column<n;column++)
                {
                    rowStr.append(board[row][column]); // copying each entry of the board in the string
                }
                temp.add(new String(rowStr)); // copying the row string in the list
            }
            result.add(temp);
            return ;
        }
        // traverses row from top to bottom
        for(int row=0;row<n;row++)
        {
            if(leftRow[row]==0 && upperDiagonal[row+col]==0 && lowerDiagonal[n-1+row-col]==0) // checks if the placement is valid
            {
                // marking
                board[row][col]='Q';
                leftRow[row]=1;
                upperDiagonal[row+col]=1;
                lowerDiagonal[n-1+row-col]=1;
                // traverses columns from left to right
                place(n,board,result,leftRow,upperDiagonal,lowerDiagonal,col+1);
                // unmarking and backtracking
                board[row][col]='.';
                leftRow[row]=0;
                upperDiagonal[row+col]=0;
                lowerDiagonal[n-1+row-col]=0;
            }
        }
    }
}

class Solution3 
{
    public List<List<String>> solveNQueens(int n) 
    {
        // recursion with manual checks
        // recursion traverses column(left to right) and for loop traverses row(top to bottom);
        List<List<String>> result=new ArrayList<>();
        // creating a chess board and marking
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                board[i][j]='.';
            }
        }
        place(n,board,result,0);
        return result;
    }
    public void place(int n,char[][] board,List<List<String>> result,int col)
    {
        // if all the columns are succesfully filled
        if(col==n)
        {
            List<String> temp=new ArrayList<>();
            // traverses row one by one from top to bottom
            for(int row=0;row<n;row++)
            {
                // string to add the row Entries
                StringBuilder rowStr=new StringBuilder();
                // traverses column one by one from left to right
                for(int column=0;column<n;column++)
                {
                    rowStr.append(board[row][column]); // copying each entry of the board in the string
                }
                temp.add(new String(rowStr));  // copying the row string in the list
            }
            result.add(temp);
            return ;
        }
        // traverses row from top to bottom
        for(int row=0;row<n;row++)
        {
            if(isSafe(row,col,board,n)) // checks if the placement is valid
            {
                board[row][col]='Q';  // marking
                place(n,board,result,col+1);  // traverses columns from left to right
                board[row][col]='.';   // unmarking and backtracking
            }
        }
    }
    public boolean isSafe(int row,int col,char[][]board,int n)
    {
        // safeguarding the original values
        int originalRow=row;
        int originalCol=col;

        // upperDiagonal check
        while(row>=0 && col>=0)
        {
            if(board[row][col]=='Q')
            {
                return false;
            }
            row--;
            col--;
        }

        row=originalRow;
        col=originalCol;
        // lowerDiagonal check
        while(row<n && col>=0)
        {
            if(board[row][col]=='Q')
            {
                return false;
            }
            row++;
            col--;
        }

        row=originalRow;
        col=originalCol;
        // leftRow check
        while(col>=0)
        {
            if(board[row][col]=='Q')
            {
                return false;
            }
            col--;
        }
        return true;
    }
}

class Solution4 
{
    public List<List<String>> solveNQueens(int n) 
    {
        // recursion with manual checks
        // recursion traverses column(left to right) and for loop traverses row(top to bottom);
        List<List<String>> result=new ArrayList<>();
        // creating a chess board and marking
        char [][]board=new char[n][n];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                board[i][j]='.';
            }
        }
        place(n,board,result,0);
        return result;
    }
    public void place(int n,char[][] board,List<List<String>> result,int col)
    {
        // if all the columns are succesfully filled
        if(col==n)
        {
            List<String> temp=new ArrayList<>();
            // traverses row one by one from top to bottom
            for(int row=0;row<n;row++)
            {
                temp.add(new String(board[row])); // copying the entire row into the list
            }
            result.add(temp);
            return ;
        }
        for(int row=0;row<n;row++) // traverses row from top to bottom
        {
            if(isSafe(row,col,board,n)) // checks if the placement is valid
            {
                board[row][col]='Q'; // marking
                place(n,board,result,col+1);  // traverses columns from left to right
                board[row][col]='.';  // unmarking and backtracking
            }

        }
    }
    public boolean isSafe(int row,int col,char[][] board,int n)
    {
        // safeguarding the original values
        int originalRow=row;
        int originalCol=col;


        // upperDiagonal check
        while(row>=0 && col>=0)
        {
            if(board[row][col]=='Q')
            {
                return false;
            }
            row--;
            col--;
        }

        row=originalRow;
        col=originalCol;
        // lowerDiagonal check
        while(row<n && col>=0)
        {
            if(board[row][col]=='Q')
            {
                return false;
            }
            row++;
            col--;
        }

        row=originalRow;
        col=originalCol;
        // leftRow check
        while(col>=0)
        {
            if(board[row][col]=='Q')
            {
                return false;
            }
            col--;
        }
        return true;
    }
}