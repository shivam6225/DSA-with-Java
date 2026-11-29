package questions;

public class NQueensII {

    class Solution {
        boolean[][] board;
        public int totalNQueens(int n) {
            board = new boolean[n][n];
            return placeQueens(0);
        }

        public int placeQueens(int row){
            if(row==board.length){
                return 1;
            }

            int count=0;

            for(int col=0;col<board.length;col++){
                if(isSafe(row,col)){
                    board[row][col]=true;
                    count+=placeQueens(row+1);
                    board[row][col]=false;
                }
            }

            return count;
        }

        public boolean isSafe(int row,int col){
            for(int i=0;i<row;i++){
                if(board[i][col]){
                    return false;
                }
            }

            int maxLeft = Math.min(row,col);
            for(int i=0;i<=maxLeft;i++){
                if(board[row-i][col-i]){
                    return false;
                }
            }

            int maxRight = Math.min(row,board.length-col-1);
            for(int i=0;i<=maxRight;i++){
                if(board[row-i][col+i]){
                    return false;
                }
            }

            return true;
        }
    }
}
