package questions;

public class UniquePathIII {

    class Solution {
        int m;
        int n;

        public int uniquePathsIII(int[][] grid) {
            m=grid.length-1;
            n=grid[0].length-1;
            int sRow=0;
            int sCol=0;
            int steps=1;
            for(int i=0;i<=m;i++){
                for(int j=0;j<=n;j++){
                    if(grid[i][j]==0) {
                        steps++;
                    }
                    else if(grid[i][j]==1){
                        sRow=i;
                        sCol=j;
                    }
                }
            }
            return mazePath(grid,sRow,sCol,steps);
        }

        public int mazePath(int[][] grid,int row,int col,int steps){
            if(grid[row][col]==2){
                if(steps==0) return 1;
                return 0;
            }

            if(grid[row][col]==-1 || grid[row][col]==3){
                return 0;
            }

            int down=0;
            int up=0;
            int right=0;
            int left=0;

            grid[row][col]=3;
            if(row<m){
                down=mazePath(grid,row+1,col,steps-1);
            }
            if(col<n){
                right=mazePath(grid,row,col+1,steps-1);
            }
            if(row>0){
                up=mazePath(grid,row-1,col,steps-1);
            }
            if(col>0){
                left=mazePath(grid,row,col-1,steps-1);
            }
            grid[row][col]=0;

            return down+up+right+left;
        }
    }
}
