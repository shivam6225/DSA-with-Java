package questions;
import java.util.*;

public class UniquePaths {
    class Solution {
        public int uniquePaths(int m, int n) {
            int[][] maze = new int[m][n];

            for(int[] arr:maze){
                Arrays.fill(arr,1);
            }

            for(int row=1;row<m;row++){
                for(int col=1;col<n;col++){
                    maze[row][col]=maze[row-1][col]+maze[row][col-1];
                }
            }

            return maze[m-1][n-1];
        }
    }
}
