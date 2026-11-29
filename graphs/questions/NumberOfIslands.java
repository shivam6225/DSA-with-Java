package questions;

public class NumberOfIslands {

    class Solution {
        int m;
        int n;
        public int numIslands(char[][] grid) {
            if(grid==null||grid.length==0){
                return 0;
            }

            m=grid.length;
            n=grid[0].length;
            int num = 0;
            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    if(grid[i][j]=='1'){
                        num++;
                        dfs(grid,i,j);
                    }
                }
            }

            return num;
        }

        public void dfs(char[][] grid,int row,int col){
            if(row<0 || col<0 || row>=m || col>=n || grid[row][col]=='0'){
                return;
            }

            grid[row][col]='0';

            dfs(grid,row-1,col);
            dfs(grid,row,col-1);
            dfs(grid,row+1,col);
            dfs(grid,row,col+1);
        }
    }


}
