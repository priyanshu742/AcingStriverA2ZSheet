
/*

Create a program that fills in the blank cells in a Sudoku puzzle to solve it.
Every sudoku solution needs to follow to these guidelines:
1) In every row, the numbers 1 through 9 must appear exactly once.
2) In every column, the numbers 1 through 9 must appear exactly once.
3) In each of the grid's nine 3x3 sub-boxes, the numbers 1 through 9 must appear exactly once.
Empty cells are indicated by the '.' character.

Example 1:
Input : board = [ ["5", "3", ".", ".", "7", ".", ".", ".", "."] , ["6", ".", ".", "1", "9", "5", ".", ".", "."] , [".", "9", "8", ".", ".", ".", ".", "6", "."] , ["8", ".", ".", ".", "6", ".", ".", ".", "3"] , ["4", ".", ".", "8", ".", "3", ".", ".", "1"] , ["7", ".", ".", ".", "2", ".", ".", ".", "6"] , [".", "6", ".", ".", ".", ".", "2", "8", "."] , [".", ".", ".", "4", "1", "9", ".", ".", "5"] , [".", ".", ".", ".", "8", ".", ".", "7", "9"] ]
https://static.takeuforward.org/content/1789481664_GI3l2deY.webp
Output : [["5","3","4","6","7","8","9","1","2"],["6","7","2","1","9","5","3","4","8"],["1","9","8","3","4","2","5","6","7"],["8","5","9","7","6","1","4","2","3"],["4","2","6","8","5","3","7","9","1"],["7","1","3","9","2","4","8","5","6"],["9","6","1","5","3","7","2","8","4"],["2","8","7","4","1","9","6","3","5"],["3","4","5","2","8","6","1","7","9"]]
https://static.takeuforward.org/content/1789481672_RAKKUczv.webp
Explanation : The Input and Output boards are shown above.

Example 2:
Input : board = [ [ ".", ".", ".", ".", ".", ".", "7", ".", ".", ], [ "7", ".", "5", ".", ".", ".", "9", ".", ".", ], [ ".", ".", ".", "9", "7", "5", "4", "3", "1", ], [ "9", ".", ".", ".", "4", "1", ".", ".", "7", ], [ ".", "5", ".", "8", ".", "7", "6", "4", ".", ], [ ".", "7", ".", ".", "2", ".", ".", ".", ".", ], [ ".", "4", ".", ".", ".", ".", ".", "6", "9", ], [ "1", "6", ".", "4", "3", ".", ".", ".", ".", ], [ ".", ".", ".", ".", "6", "2", "3", ".", "4", ] ]
https://static.takeuforward.org/content/1789481683_x6usH2Qu.webp
Output : [ [ "4", "1", "9", "3", "8", "6", "7", "5", "2", ], [ "7", "3", "5", "2", "1", "4", "9", "8", "6", ], [ "8", "2", "6", "9", "7", "5", "4", "3", "1", ], [ "9", "8", "3", "6", "4", "1", "5", "2", "7", ], [ "2", "5", "1", "8", "9", "7", "6", "4", "3", ], [ "6", "7", "4", "5", "2", "3", "1", "9", "8", ], [ "3", "4", "7", "1", "5", "8", "2", "6", "9", ], [ "1", "6", "2", "4", "3", "9", "8", "7", "5", ], [ "5", "9", "8", "7", "6", "2", "3", "1", "4", ] ]
https://static.takeuforward.org/content/1789481691_D58QP3Xg.webp
Explanation : The Input and output board are shown above.


Constraints:
board.length = 9
board[i].length = 9
board[i][j] is a digit or '.'
It is guaranteed that input board has only one solution.

HARD
*/

class Solution 
{
    public void solveSudoku(char[][] board) 
    {
        solve(board);
    }
    public boolean solve(char[][] board)
    {
        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                if(board[i][j]=='.') // if the cell is empty
                {
                    for(char c='1';c<='9';c++) // checking all the possible digits
                    {
                        if(isValid(board,c,i,j)) // if the value does not repeat in the entire column,row and cell
                        {
                            board[i][j]=c; // marking
                            if(solve(board)==true)
                            {
                                return true;
                            }
                            else
                            {
                                board[i][j]='.'; // unmarking
                            }
                        }
                    }
                    return false; // if no value is posssible to fill
                }
            }
        }
        return true; // if all the cells are filled in the last try
    }
    public boolean isValid(char[][] board,char c,int row,int col)
    {
        for(int i=0;i<9;i++)
        {
            if(board[row][i]==c)   // checking col from 0 to 9 (left to right)
            {
                return false;
            }
            if(board[i][col]==c)  // checking row from 0 to 9 (top to bottom)
            {
                return false;
            }
            if(board[3*(row/3)+i/3][3*(col/3)+i%3]==c) // checking the entire cell
            {
                return false;
            }
        }
        return true;
    }
}