import java.util.ArrayList;
import java.util.List;

/* 

Given a grid of dimensions n x n. A rat is placed at coordinates (0, 0) and wants to reach at coordinates (n-1, n-1).
Find all possible paths that rat can take to travel from (0, 0) to (n-1, n-1). 
The directions in which rat can move are 'U' (up) , 'D' (down) , 'L' (left) , 'R' (right).
The value 0 in grid denotes that the cell is blocked and rat cannot use that cell for travelling, whereas value 1 represents that rat can travel through the cell. 
If the cell (0, 0) has 0 value, then mouse cannot move to any other cell.

Note :
In a path no cell can be visited more than once.
If there is no possible path then return empty vector.

Example 1:
Input : n = 4 , grid = [ [1, 0, 0, 0] , [1, 1, 0, 1], [1, 1, 0, 0], [0, 1, 1, 1] ]
Output : [ "DDRDRR" , "DRDDRR" ]
Explanation : The rat has two different path to reach (3, 3).
The first path is (0, 0) => (1, 0) => (2, 0) => (2, 1) => (3, 1) => (3, 2) => (3, 3).
The second path is (0,0) => (1,0) => (1,1) => (2,1) => (3,1) => (3,2) => (3,3).

Example 2:
Input : n = 2 , grid = [ [1, 0] , [1, 0] ]
Output : [ ]
Explanation : There is no path that rat can choose to travel from (0,0) to (1,1).


Constraints:
2 <= n <= 5

MEDIUM
*/

class Solution1
{
    public List<String> findPath(int[][] grid) 
    {
        int n=grid.length;
        StringBuilder path=new StringBuilder();
        List<String> result=new ArrayList<>();
        // only begin if the first and last entry is not blocked
        if(grid[0][0]==1 && grid[n-1][n-1]==1)
        {
            find(grid,path,result,n,0,0);
        }
        return result;
    }
    public void find(int [][]grid,StringBuilder path,List<String> result,int n,int row,int col)
    {
        // following lexographical order
        if(row<0 || col<0 || row>=n || col>=n || grid[row][col]==0) // checking if the position is valid and not blocked
        {
            return ;
        }
        if(row==n-1 && col==n-1)   // if the rat has reached his destination
        {
            result.add(new String(path));
            return ;
        }

        //marking the postition
        grid[row][col]=0;   

        // moving down
        path.append('D');
        find(grid,path,result,n,row+1,col);
        path.deleteCharAt(path.length()-1); // backtracking

        // moving left
        path.append('L');
        find(grid,path,result,n,row,col-1);
        path.deleteCharAt(path.length()-1); // backtracking

        // moving right
        path.append('R');
        find(grid,path,result,n,row,col+1);
        path.deleteCharAt(path.length()-1); // backtracking

        // moving up
        path.append('U');
        find(grid,path,result,n,row-1,col);
        path.deleteCharAt(path.length()-1); // backtracking

        // unmarking the position  and backtracking
        grid[row][col]=1;
    }
}

class Solution2
{
    public List<String> findPath(int[][] grid) 
    {
        int n=grid.length;
        StringBuilder path=new StringBuilder();
        List<String> result=new ArrayList<>();
        int []rowMov={+1,0,0,-1}; // moving down,left,right,up
        int []colMov={0,-1,+1,0};  // moving down,left,right,up
        // only begin if the first and last entry is not blocked
        if(grid[0][0]==1 && grid[n-1][n-1]==1)
        {
            find(grid,path,result,n,0,0,rowMov,colMov);
        }
        return result;
    }
    public void find(int [][]grid,StringBuilder path,List<String> result,int n,int row,int col,int []rowMov,int []colMov)
    {
        // following lexographical order
        if(row<0 || col<0 || row>=n || col>=n || grid[row][col]==0) // checking if the position is valid and not blocked
        {
            return ;
        }
        if(row==n-1 && col==n-1)   // if the rat has reached his destination
        {
            result.add(new String(path));
            return ;
        }
        // marking
        grid[row][col]=0;   
        String dir="DLRU";
        // exploring all 4 directions
        for(int i=0;i<4;i++) 
        {
            int nextRow=row+rowMov[i];
            int nextCol=col+colMov[i];
            path.append(dir.charAt(i));
            find(grid,path,result,n,nextRow,nextCol,rowMov,colMov);
            path.deleteCharAt(path.length()-1); 
        }
        // unmarking
        grid[row][col]=1;   
    }
}

class Solution3 
{
    public List<String> findPath(int[][] grid) 
    {
        // using an extra 2D array to mark the visited cells
        int n=grid.length;
        StringBuilder path=new StringBuilder();
        List<String> result=new ArrayList<>();
        int [][]visited=new int[n][n]; // extra array
        // only begin if the first and last entry is not blocked
        if(grid[0][0]==1 && grid[n-1][n-1]==1)
        {
            find(grid,path,result,n,0,0,visited);
        }
        return result;
    }
    public void find(int [][]grid,StringBuilder path,List<String> result,int n,int row,int col,int [][] visited)
    {
        // following lexographical order
        if(row==n-1 && col==n-1)   // if the rat has reached his destination
        {
            result.add(new String(path));
            return ;
        }

        // moving down
        if(row+1<n && visited[row+1][col]==0 && grid[row+1][col]==1)
        {
            // marking
            path.append('D');
            visited[row][col]=1;
            find(grid,path,result,n,row+1,col,visited);
            // backtracking
            path.deleteCharAt(path.length()-1); 
            visited[row][col]=0;
        }

        // moving left
        if(col-1>=0 && visited[row][col-1]==0 && grid[row][col-1]==1)
        {
            // marking
            path.append('L');
            visited[row][col]=1;
            find(grid,path,result,n,row,col-1,visited);
            // backtracking
            path.deleteCharAt(path.length()-1);
            visited[row][col]=0;
        }

        // moving right
        if(col+1<n && visited[row][col+1]==0 && grid[row][col+1]==1)
        {
            // marking
            path.append('R');
            visited[row][col]=1;
            find(grid,path,result,n,row,col+1,visited);
            // backtracking
            path.deleteCharAt(path.length()-1);
            visited[row][col]=0;
        }

        // moving up
        if(row-1>=0 && visited[row-1][col]==0 && grid[row-1][col]==1)
        {    
            // marking
            path.append('U');
            visited[row][col]=1;
            find(grid,path,result,n,row-1,col,visited);
            // backtracking
            path.deleteCharAt(path.length()-1);
            visited[row][col]=0;
        }
    }
}

class Solution4 
{
    public List<String> findPath(int[][] grid) 
    {
        // using an extra 2D array to mark the visited cells
        int n=grid.length;
        StringBuilder path=new StringBuilder();
        List<String> result=new ArrayList<>();
        int [][]visited=new int[n][n]; // extra array
        int []rowMov={+1,0,0,-1}; // moving down,left,right,up
        int []colMov={0,-1,+1,0}; // moving down,left,right,up
        // only begin if the first and last entry is not blocked
        if(grid[0][0]==1 && grid[n-1][n-1]==1)
        {
            find(grid,path,result,n,0,0,visited,rowMov,colMov);
        }
        return result;
    }
    public void find(int [][]grid,StringBuilder path,List<String> result,int n,int row,int col,int [][] visited,int []rowMov,int []colMov)
    {
        // following lexographical order
        if(row==n-1 && col==n-1)   // if the rat has reached his destination
        {
            result.add(new String(path));
            return ;
        }
        String dir="DLRU";
        // exploring all 4 directions
        for(int i=0;i<4;i++)
        {
            int nextRow=row+rowMov[i]; 
            int nextCol=col+colMov[i];
            // checking if the index is valid,unblocked and unvisted
            if(nextRow>=0 && nextCol>=0 && nextRow<n && nextCol<n && visited[nextRow][nextCol]==0 && grid[nextRow][nextCol]==1)
            {
                // marking
                visited[row][col]=1;
                path.append(dir.charAt(i));
                find(grid,path,result,n,nextRow,nextCol,visited,rowMov,colMov);
                // unmarking and backtracking
                visited[row][col]=0;
                path.deleteCharAt(path.length()-1);
            }
        }
    }
}