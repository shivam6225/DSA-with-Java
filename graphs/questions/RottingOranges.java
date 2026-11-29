package questions;

import java.util.*;
public class RottingOranges {

    class Solution {
        public int orangesRotting(int[][] grid) {
            Queue<int[]> queue = new LinkedList<>();

            int countFresh=0;
            int R=grid.length;
            int C=grid[0].length;
            for(int i=0;i<grid.length;i++){
                for(int j=0;j<grid[0].length;j++){
                    if(grid[i][j]==2){
                        queue.offer(new int[]{i,j});
                    }
                    else if(grid[i][j]==1){
                        countFresh++;
                    }
                }
            }

            if(countFresh==0) return 0;
            int count=0;
            int[][] dirs = {
                    {0,1},{1,0},{0,-1},{-1,0}
            };

            while(!queue.isEmpty()){
                count++;
                int size=queue.size();
                for(int i=0;i<size;i++){
                    int[] pair = queue.poll();
                    int row = pair[0];
                    int col = pair[1];
                    for(int[] dir:dirs){
                        int r=row+dir[0];
                        int c=col+dir[1];
                        if(r<0 || c<0 || r>=R || c>=C || grid[r][c]==0 || grid[r][c]==2){
                            continue;
                        }
                        grid[r][c]=2;
                        queue.add(new int[]{r,c});
                        countFresh--;
                    }
                }
                if(countFresh==0) break;
            }

            return countFresh==0?count:-1;
        }
    }
}
